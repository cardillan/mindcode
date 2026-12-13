package io.github.cardillan.mindcode.compiler;

import io.github.cardillan.mindcode.common.InputFile;
import io.github.cardillan.mindcode.common.InputFiles;
import io.github.cardillan.mindcode.common.TextOffset;
import io.github.cardillan.mindcode.compiler.ast.nodes.AstRequire;
import io.github.cardillan.mindcode.compiler.ast.nodes.AstRequireFile;
import io.github.cardillan.mindcode.compiler.ast.nodes.AstRequireLibrary;
import io.github.cardillan.mindcode.messages.ERR;
import io.github.cardillan.mindcode.messages.MessageConsumer;
import io.github.cardillan.mindcode.messages.SourcePositionTranslator;
import io.github.cardillan.mindcode.profile.CompilerProfile;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/// The RequirementsProcessor class is responsible for processing and managing dependency
/// requirements in the context of a compilation. It handles loading input files and system
/// libraries, as well as reporting issues related to requirement handling.
///
/// This class extends AbstractMessageEmitter, leveraging its messaging utilities to report
/// warnings, errors, and other informational messages during the execution.
@NullMarked
public class RequirementsProcessor extends CompilerMessageEmitter {
    private static final Map<String, InputFile> LIBRARY_SOURCES = new ConcurrentHashMap<>();

    private final CompilerProfile profile;
    private final InputFiles inputFiles;

    public RequirementsProcessor(MessageConsumer messageConsumer, CompilerProfile profile, InputFiles inputFiles) {
        super(messageConsumer);
        this.inputFiles = inputFiles;
        this.profile = profile;
    }

    public @Nullable InputFile loadFile(InputFile inputFile, AstRequire requirement) {
        String name = requirement.getName();
        if (requirement.isLibrary()) {
            return loadLibrary((AstRequireLibrary) requirement);
        } else if (inputFiles.hasPackagedFile(requirement.getName())) {
            // A packaged file is stored as a code snippet(s) in the main file
            return inputFiles.registerFile(inputFiles.getBasePath().resolve(name),
                    inputFiles.getPackagedFile(name), packagedFileTranslator(name));
        } else if (profile.isWebApplication()) {
            error(requirement, ERR.REQUIRE_WEBAPP_EXT_UNSUPPORTED);
            return null;
        } else {
            Path basePath = inputFile.getPath().getParent();
            return loadFileInternal((AstRequireFile) requirement,
                    basePath == null ? inputFiles.getBasePath().resolve(name) : basePath.resolve(name));
        }
    }

    private SourcePositionTranslator packagedFileTranslator(String name) {
        TextOffset textOffset = inputFiles.getPackagedTextOffset(name);
        return p -> textOffset.apply(p, inputFiles.getMainInputFile());
    }

    private @Nullable InputFile loadFileInternal(AstRequireFile requirement, Path path) {
        try {
            String code = Files.readString(path, StandardCharsets.UTF_8);
            return inputFiles.registerFile(path, code, SourcePositionTranslator.EMPTY);
        } catch (IOException e) {
            error(requirement.getFile(), ERR.REQUIRE_ERROR_READING_FILE, path);
            return null;
        }
    }

    private @Nullable InputFile loadLibrary(AstRequireLibrary requirement) {
        return LIBRARY_SOURCES.computeIfAbsent(requirement.getName(), s -> loadLibraryFromResource(requirement));
    }

    private @Nullable InputFile loadLibraryFromResource(AstRequireLibrary requirement) {
        String libraryName = requirement.getName();
        try {
            InputFile library = loadSystemLibrary(libraryName);
            if (library == null) {
                error(requirement.getLibrary(), ERR.REQUIRE_UNKNOWN_SYSTEM_LIBRARY, libraryName);
            }
            return library;
        } catch (IOException e) {
            error(requirement, ERR.REQUIRE_ERROR_READING_SYSTEM_FILE, libraryName);
            throw new MindcodeInternalError(e, ERR.REQUIRE_ERROR_READING_SYSTEM_FILE, libraryName);
        }
    }

    private @Nullable InputFile loadSystemLibrary(String libraryName) throws IOException {
        try (InputStream resource = MindcodeCompiler.class.getResourceAsStream("/library/" + libraryName + ".mnd")) {
            if (resource == null) {
                return null;
            }
            try (final InputStreamReader reader = new InputStreamReader(resource)) {
                final StringWriter out = new StringWriter();
                reader.transferTo(out);
                return inputFiles.registerLibraryFile(Path.of(libraryName), out.toString());
            }
        }
    }
}
