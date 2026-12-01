package io.github.cardillan.mindcode.compiler.functions;

import io.github.cardillan.mindcode.compiler.functions.FunctionMapper.FunctionSample;
import io.github.cardillan.mindcode.compiler.generation.variables.StandardNameCreator;
import io.github.cardillan.mindcode.compiler.postprocess.LogicInstructionPrinter;
import io.github.cardillan.mindcode.logic.instructions.InstructionProcessor;
import io.github.cardillan.mindcode.logic.instructions.InstructionProcessorFactory;
import io.github.cardillan.mindcode.logic.opcodes.*;
import io.github.cardillan.mindcode.util.Tuple2;
import org.jspecify.annotations.NullMarked;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

import static io.github.cardillan.mindcode.logic.opcodes.ProcessorType.W;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

@NullMarked
public class FunctionReferenceGeneratorTest extends AbstractFunctionMapperTest {

    private static final String SYNTAX_REL_PATH = ".." + File.separatorChar + "doc" + File.separatorChar + "syntax" + File.separatorChar;

    private static final String PREAMBLE = """
            This document contains function reference for all built-in Mindcode functions. Functions are grouped by the
            instruction they encapsulate so that functions with similar logic are listed together. The Mindcode source
            listed in the **Function call** column is compiled to the instruction in the **Generated instruction**
            column.
            
            In some cases, a single instruction can be generated in more than one way (e.g., the `radar` instruction,
            which can be written as a `turret.radar` function, or as a `radar` function which takes `turret` as a parameter).
            Both ways are identical. Additionally, some functions have output parameters, which are marked by the `out` modifier.
            Output parameters are optional, and you may omit them if you don't need the value they return. Mindcode allows
            you to omit all optional arguments, but in this case the entire instruction will be considered useless
            and may be removed by the optimizer.
            
            Instruction names in this documentation are present as they appear in the Mindustry user interface. Examples of
            generated code use mlog opcodes.
            """;

    private static final String[] navigation = {
            "Function reference for target `6.0`", "FUNCTIONS-60.markdown",
            "Function reference for target `7.0`", "FUNCTIONS-70.markdown",
            "Function reference for target `7.1`", "FUNCTIONS-71.markdown",
            "Function reference for target `8.0`", "FUNCTIONS-80.markdown",
            "Function reference for target `8.1`", "FUNCTIONS-81.markdown",
            "Function reference for target `8.2`", "FUNCTIONS-82.markdown",
    };

    private static final Set<Opcode> RELEASED_OPCODES =
            MindustryOpcodeVariants.getSpecificOpcodeVariants(ProcessorVersion.V7A, W)
                    .stream()
                    .map(OpcodeVariant::opcode)
                    .collect(Collectors.toSet());

    @Test
    void createFunctionReferenceForV6() throws IOException {
        createFunctionReference(ProcessorVersion.V6);
    }

    @Test
    void createFunctionReferenceForV7() throws IOException {
        createFunctionReference(ProcessorVersion.V7);
    }

    @Test
    void createFunctionReferenceForV7A() throws IOException {
        createFunctionReference(ProcessorVersion.V7A);
    }

    @Test
    void createFunctionReferenceForV8A() throws IOException {
        createFunctionReference(ProcessorVersion.V8A);
    }

    @Test
    void createFunctionReferenceForV8B() throws IOException {
        createFunctionReference(ProcessorVersion.V8B);
    }

    @Test
    void createFunctionReferenceForV8C() throws IOException {
        createFunctionReference(ProcessorVersion.V8C);
    }

    private List<Tuple2<Opcode, Category>> getInstructions(InstructionProcessor processor, List<FunctionSample> samples) {
        return processor.getMetadata().getAllLogicStatements().stream()
                .map(s -> Tuple2.of(Opcode.fromOpcode(s.opcode()), findCategory(s.categoryName())))
                .filter(s -> samples.stream().anyMatch(v -> v.instruction().getOpcode() == s.e1()))
                .sorted(Tuple2.comparingFromRight(Opcode::getOpcode, c -> c))
                .toList();
    }

    private Category findCategory(String name) {
        try {
            return name.isEmpty() ? Category.unknown : Category.valueOf(name);
        } catch (IllegalArgumentException ex) {
            throw new RuntimeException("Illegal category " + name);
        }
    }

    private void createFunctionReference(ProcessorVersion version) throws IOException {
        assertTrue(new File(SYNTAX_REL_PATH + "SYNTAX.markdown").isFile());
        InstructionProcessor processor = InstructionProcessorFactory.getInstructionProcessor(version, W, new StandardNameCreator(false));
        FunctionMapper mapper = createFunctionMapper(processor);
        List<FunctionSample> samples = assertDoesNotThrow(mapper::generateSamples);

        try (final PrintWriter w = new PrintWriter(SYNTAX_REL_PATH + "FUNCTIONS-" + version.major + version.minor + ".markdown", StandardCharsets.UTF_8)) {
            w.println("# Function reference for target `" + version.major + "." + version.minor + "`");
            w.println();
            w.print(PREAMBLE.replaceAll("\n", System.lineSeparator()));
            w.println();
            w.println("# Index");
            w.println();

            List<Tuple2<Opcode, Category>> instructions = getInstructions(processor, samples);

            Category lastCategory = null;
            for (Tuple2<Opcode, Category> instruction : instructions) {
                Opcode opcode = instruction.e1();
                Category category = instruction.e2();

                if (category != lastCategory) {
                    lastCategory = category;
                    w.println("* " + category.title);
                }

                w.println("  * [Instruction " + instructionName(opcode) + "](#instruction-" + linkify(opcode) + ")");
            }

            lastCategory = null;
            for (Tuple2<Opcode, Category> instruction : instructions) {
                Opcode opcode = instruction.e1();
                Category category = instruction.e2();

                if (category != lastCategory) {
                    lastCategory = category;
                    w.println();
                    w.println("# " + category.title);
                    if (category == Category.world) {
                        w.println();
                        w.println("These instructions are only available to the World Processor,");
                        w.println("which can be placed in map editor or sandbox in Mindustry 7 or higher.");
                    }
                }

                printOpcode(processor, w, opcode, samples);
            }

            int prev = 2 * version.ordinal() - 2;
            int next = prev + 4;
            w.println();
            w.println("---");
            w.println();

            if (prev >= 0) w.printf("[&#xAB; Previous: %s](%s) &nbsp; | &nbsp; ", navigation[prev], navigation[prev + 1]);
            w.printf("[Up: Logic functions](FUNCTIONS.markdown)");
            if (next < navigation.length - 1) w.printf(" &nbsp; [Next: %s &#xBB;](%s)", navigation[next], navigation[next + 1]);
            w.println();
        }
    }

    private String opcodeHint(InstructionProcessor processor, Opcode opcode) {
        return processor.getMetadata().getLogicStatementByOpcode(opcode.getOpcode())
                .map(statement -> statement.hint()
                        .replaceAll("\\[accent]([^\\[]+)\\[]", "**$1**")
                        .replaceAll("([\\[\\]])", "\\\\$1")
                        .replaceAll("(@\\w+|true|false|null)", "`$1`")
                        .replaceAll("(?s)Example:\n(.*)", "Example:\n```\n$1\n```")
                ).orElse("");
    }

    private void printOpcode(InstructionProcessor processor, PrintWriter w, Opcode opcode, List<FunctionSample> samples) {
        if (samples.stream().noneMatch(v -> v.instruction().getOpcode() == opcode)) {
            return;
        }

        w.println();
        w.println("## Instruction " + instructionName(opcode));
        w.println();
        w.println(opcodeHint(processor, opcode));
        w.println();
        w.println("[Yruei's documentation](" + yrueiDocsLink(opcode) + ")");
        w.println();
        String padding1 = String.join("", Collections.nCopies(80, "&nbsp;"));
        String padding2 = String.join("", Collections.nCopies(50, "&nbsp;"));
        w.println("|Function&nbsp;call" + padding1 + "|Generated&nbsp;instruction" + padding2 + "|");
        w.println("|-------------|---------------------|");

        samples.stream()
                .filter(v -> v.instruction().getOpcode() == opcode)
                .sorted(Comparator.comparingInt(FunctionSample::order))
                .forEach(s -> printSample(processor, w, s));
    }

    private void printSample(InstructionProcessor processor, PrintWriter w, FunctionSample sample) {
        w.print("|`");
        w.print(sample.functionCall());
        w.print("`");
        if (!sample.note().isEmpty()) {
            w.print("<br/>");
            w.print(sample.note().replace('\'', '`'));
        } else {
            sample.instruction().getTypedArguments().forEach(arg -> printPossibleValues(processor, w, arg));
        }
        w.print("|`");
        w.print(LogicInstructionPrinter.toString(processor, sample.instruction()));
        w.println("`|");
    }

    private void printPossibleValues(InstructionProcessor processor, PrintWriter w, TypedArgument arg) {
        Collection<String> values = arg.type().getVersionKeywords(processor.getProcessorVersion()).stream().sorted().toList();
        if (arg.type().isKeyword()) {
            w.print("<br/>`");
            w.print(arg.argument().toMlog());
            w.print("` - one of `:");
            w.print(String.join("`, `:", values));
            w.print("`.");
        } else if (!arg.type().isSelector() && !values.isEmpty()) {
            w.print("<br/>`");
            w.print(arg.argument().toMlog());
            w.print("` - accepts `");
            w.print(String.join("`, `", values));
            w.print("`.");
        }
    }

    private static String instructionName(Opcode opcode) {
        String s = opcode.getName();
        StringBuilder result = new StringBuilder(2 * s.length() + 10)
                .append('`').append(opcode.getOpcode()).append("` (");

        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (i > 0 && Character.isUpperCase(c)) {
                result.append(' ');
            }

            result.append(c);
        }

        return result.append(")").toString();
    }

    private static String linkify(Opcode opcode) {
        return instructionName(opcode).toLowerCase().replaceAll("[`()]", "").replace(' ', '-');
    }

    private static String yrueiDocsLink(Opcode opcode) {
        return "https://yrueii.github.io/MlogDocs/#" + linkify(opcode);
    }

    private enum Category {
        io          ("Input & Output"),
        block       ("Block Control"),
        operation   ("Operations"),
        control     ("Flow Control"),
        unit        ("Unit Control"),
        world       ("World"),
        unknown     ("Processor instructions"),
        ;

        final String title;

        Category(String title) {
            this.title = title;
        }

        public String getTitle() {
            return title;
        }
    }
}
