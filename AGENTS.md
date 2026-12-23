# AGENTS.md — Mindcode

Mindcode is a high-level procedural language compiled to Mindustry Logic (mlog). Maven multi-module repo (`io.github.cardillan.mindcode:mindcode`, `${revision}=3.21.8`) with a Spring Boot API and SvelteKit frontend.

## Module dependencies

```
annotations                       (@AstNode / @BaseClass annotation processor)
    ↑ (-proc:full)
compiler                          (grammar, AST, codegen, optimizer, IR, emulator, system library, mimex)
    ↑
 ├── exttest                      (extended config-matrix stress runner; fat jar mindcode-exttest.jar)
 ├── schemacode                   (schematic language compiler/decompiler)
 │      ↑
 │      ├── samples               (webapp sample programs)
 │      │      ↑
 │      ├── toolapp               (CLI; fat jar mindcode.jar)
 │      └── webapp                (Spring Boot API + SvelteKit frontend)
 └── webapp (also depends directly on compiler and samples)
```
Actual POM edges: `compiler → annotations`; `schemacode, exttest, toolapp, samples, webapp → compiler`; `samples, toolapp, webapp → schemacode`; `webapp → samples`. Only `webapp` brings in Spring Boot; `compiler` is otherwise pure Java + ANTLR + JUnit.

## Compiler pipeline

`io.github.cardillan.mindcode.compiler.MindcodeCompiler.compileFiles` is the orchestrator; `CompilationPhase` (`LEXER, PARSER, AST_BUILDER, PREPROCESSOR, CALL_GRAPH, COMPILER, OPTIMIZER, PRINTER, EMULATOR, ALL`) can terminate early.

1. **Module discovery**: queue of `ModulePlacement` (input file + remote processors); `LexerParser` → `CommonTokenStream` + ANTLR parse tree (`compiler/antlr/MindcodeLexer.g4`, `MindcodeParser.g4`, generated sources committed next to grammars); `AstBuilder` (ANTLR visitor) → `AstModule`; `RequirementsProcessor` resolves `#require` and collects `AstRequire`s. `AstProgram` aggregates modules.
2. **Directives**: `DirectivePreprocessor` applies global, module, then local directives into `CompilerProfile` (option scopes via `profile/options/*`, `DirectiveProcessor`, `Target`).
3. **Semantic setup**: `StandardNameCreator`, `InstructionProcessorFactory` (selects V7/V8/V8.2 `InstructionProcessor` + Mindustry metadata), `StackTracker`, `CallGraphCreator` → `CallGraph`, `AstContext.createRootNode`, `Variables`, `DeclarationsProcessor`, `CodeAssembler`, `CompileTimeEvaluator`.
4. **Code generation**: `CodeGenerator` + `generation/builders/*` compose `ComposedAstNodeVisitor<ValueStore>` to emit `LogicInstruction`s through `CodeAssembler`; results stored as `unoptimized`.
5. **Optimization**: `VirtualInstructionResolver` + `OptimizationCoordinator` drive `Optimization` passes by `OptimizationPhase`/`OptimizationLevel` (incl. inlining, dataflow, jumps, loops, arrays, stack, dead code) with `DebugPrinter` diffs.
6. **Resolution & output**: re-expand virtuals if needed → `StackBuilder` → `AtomicBlockResolver` → temp renumbering → `FinalInstructionResolver` (variable sorting, label resolution) → `LogicInstructionPrinter`, optional `LParser` reformat, instruction/UTF-8/config size checks.
7. **Optional emulation**: `run()` builds `LogicBlock`/`EmulatorSchematic` and executes via `BasicEmulator`; results, assertions and timings are exposed by `MindcodeCompiler`.

## Important abstractions / extension points

- **Context pattern**: `CompilerContext` is a marker interface. Stage-specific interfaces (`AstBuilderContext`, `CodeGeneratorContext`, `OptimizerContext`, `VariablesContext`, `StackContext`, ...) define getters **without the `get` prefix** so tests can satisfy them with records (`TestOptimizerContext`). `MindcodeCompiler` implements nearly all of them; `ContextFactory` holds thread-local contexts and must be cleared between tests.
- **AST**: `AstMindcodeNode` / `AstBaseMindcodeNode` in `compiler/ast/nodes/`; `@AstNode` + `@BaseClass` are processed at compile time by `annotations/.../AstNodeAnnotationProcessor` (JavaPoet) into `io.github.cardillan.mindcode.generated.ast.*` (`AstNodeVisitor`, `ComposedAstNodeVisitor`, `AstIndentedPrinter`, `AstNodeToString`). `compiler/pom.xml` requires `-proc:full`; other modules use `-proc:none`.
- **Codegen/IR**: `CodeAssembler` tracks the active `AstContext` tree (`astcontext/AstContext`, `AstContextType`, `AstSubcontextType`) attached to instructions; `generation/variables/Variables`, `NameCreator`/`StandardNameCreator`, `ValueStore` hierarchy handle symbols, scopes, arrays, stack and remote vars. `logic/instructions/*`, `logic/arguments/*`, `logic/opcodes/*`, `logic/mimex/*` model mlog and load Mindustry data.
- **Diagnostics**: `CompilerMessageEmitter`, `MessageConsumer`, `ListMessageLogger`, `ERR`/`WARN` constants; `safeCompile()` converts unexpected exceptions into internal-error messages. Packages use JSpecify `@NullMarked` / `@Nullable`.
- **Profiles**: `CompilerProfile` implements `GlobalCompilerProfile` and `LocalCompilerProfile`; `Target` pairs `ProcessorVersion` + `ProcessorType`. System libraries live in `compiler/src/main/resources/library/*.mnd`.

## Testing

- JUnit Jupiter 6.1.3, Surefire, JaCoCo; `junit-platform.properties` enables **parallel** execution with `@Order` class ordering.
- `compiler/src/test/java/.../AbstractCompilerTestBase` (core harness; compiles with `CompilationPhase`, `ExpectedMessages`, clears `ContextFactory`), `generation/AbstractCodeGeneratorTest` (asserts on `LogicInstruction` lists via `assertCompilesTo`), `optimization/AbstractOptimizerTest` (asserts on optimized instruction sequences).
- Script-driven suites in `.../tests/`: `AbstractProcessorTest` + `ProcessorTestBase` / `OptimizerTest` / `AlgorithmsTest` / `EulerTest` / `CaseSwitcherProcessorTestBase` use `@TestFactory` over `*.mnd` files and emulator execution (`setRun(true)`, `assert*`/`assertPrints`, output comparison). Class name switches log suffixes (`SymbolicLabels`, `Translation`) and profile flags.
- **Golden artifacts**: `.log` (compiler messages + unresolved instruction dump), `.mlog`, and `<TestClass>.txt` summaries are written into `src/test/resources/...` when tests run; inspect `git status` after a test run. `SystemLibraryTest` generates/validates `library/outputs/*` across optimization levels.
- Other suites: `samples/src/test` (compiles all samples), `schemacode/src/test` (`.msch` fixtures), `toolapp/src/test`, `webapp/src/test` (needs PostgreSQL). `exttest` is a standalone stress runner (`ExtendedTests` main, fat jar via `bin/testtool.bat`), not part of CI.

## Web application

- Backend (`webapp/src/main/java/io/github/cardillan/mindcode/webapp/`): `WebappApplication` runs `DbMigrator` (manual startup DDL) via `CommandLineRunner`; `ApiController` exposes `POST /api/compile`, `POST /api/decompile`, `POST /api/schemacode/compile`, `POST /api/schemacode/decompile`, `GET /api/source/{id}`; `ReleaseController` exposes `POST /api/releases/check` (consumed by `toolapp` CLI for version reporting/new-release info, not by the frontend); `WebConfig` serves `classpath:/static` with `200.html` SPA fallback. Persistence is Spring Data JDBC + `JdbcTemplate` against PostgreSQL (`Source`, `Execution`, `Error`); Spring Session JDBC is configured; there is no Spring Security or auth in controllers.
- Frontend (`webapp/frontend/`): SvelteKit `adapter-static` builds into `webapp/src/main/resources/static` with `200.html`; `src/lib/api.ts` (`ApiHandler`) talks to the same-origin `/api/*` JSON endpoints; `stores.svelte.ts` / `editors.svelte.ts` sync URL params `s` (source ID or sample ID) and `compilerTarget`; `src/lib/server.ts` reads version and samples from the filesystem at prerender time. Mlog Watcher WebSocket (browser → local mod, default port 9992) is separate from the backend API.
- `frontend-maven-plugin` runs `npm ci` + `npm run build` during `generate-resources` unless `-DskipFrontend=true`. Vite dev server (`http://localhost:5173`) proxies `/api` to `http://localhost:8080`.

## Build & development commands

- Full build + tests: `mvnw.cmd clean install` (Windows) / `./mvnw install` (Linux); `build.bat`, `rebuild.bat`, `build_web.bat` (npm build + `mvnw.cmd install`), CI: `mvn -B package --file pom.xml`.
- Targeted tests: `mvnw.cmd -pl compiler test` or `mvnw.cmd -pl compiler test -Dtest=ClassName`.
- CLI compiler: `toolapp/target/mindcode.jar` via `bin/mindcode` or `bin/mindcode.bat` (actions `cm`, `pm`, `cs`, `ps`).
- Webapp locally: PostgreSQL DB `mindcode_development` + `SPRING_DATASOURCE_URL/USERNAME/PASSWORD`, then `bin\webapp.bat` (Windows) or `bin/run-local` (Linux); tests use `mindcode_test` (see `.github/workflows/maven.yml`). Docker: `docker-compose up --build`. Frontend dev: `npm run dev` in `webapp/frontend` alongside running backend.
- Grammar regen: `grammar.bat` / `grammar2.bat` (ANTLR 4.13.1 jar at repo root).

## Conventions & pitfalls

- **Java version docs conflict**: CI, `system.properties`, Heroku and POM properties use Java **25** (compiler plugin `source/target 22`), Docker uses 22, `CONTRIBUTING.markdown` and CLI docs mention 22/17+. Match CI (JDK 25, Node 24).
- `compiler/src/main/resources/mimex` is a git submodule (`mimex-data`); use recursive checkout.
- Commit generated ANTLR parser files when changing `.g4`; AST visitors/printers are generated into `target/generated-sources/annotations` and are not checked in. `grammar.bat`/`grammar2.bat` have hardcoded `C:\Home\mindcode` paths and need `%JAVA_HOME%` and `unix2dos`.
- `CONTRIBUTING.markdown`: do not change syntax or make large changes without discussing first; optimizers are undocumented/fragile and unlike textbook compiler passes.
- `webapp/pom.xml` has a `heroku` profile activated by the `HEROKU` env var that deletes most repo directories after build; `webapp/pom.xml` also overrides the root `spring.version`.
- Running the full Maven build requires PostgreSQL for `webapp` tests; `-Dmaven.test.skip=true` or `-DskipFrontend=true` are available shortcuts (`Dockerfile` uses both).
