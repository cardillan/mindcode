package io.github.cardillan.mindcode.toolapp;

import io.github.cardillan.mindcode.Version;
import io.github.cardillan.mindcode.profile.CompilerProfile;
import io.github.cardillan.mindcode.toolapp.updates.UpdateChecker;
import net.sourceforge.argparse4j.ArgumentParsers;
import net.sourceforge.argparse4j.DefaultSettings;
import net.sourceforge.argparse4j.impl.Arguments;
import net.sourceforge.argparse4j.impl.type.FileArgumentType;
import net.sourceforge.argparse4j.inf.*;
import org.jspecify.annotations.NullMarked;

import java.util.EnumMap;
import java.util.Map;

@NullMarked
public class Main {

    public static final Map<ToolAppAction, Subparser> ACTION_PARSERS = new EnumMap<>(ToolAppAction.class);

    private static final CompilerProfile defaults = CompilerProfile.fullOptimizations(false, false);

    public static void main(String[] args) {
        ArgumentParser parser = createArgumentParser(Arguments.fileType().verifyCanRead(), 79);
        handleCommandLine(parser, args);
    }

    static ArgumentParser createArgumentParser(FileArgumentType inputFileType, int defaultFormatWidth) {
        ArgumentParser parser = ArgumentParsers.newFor("mindcode", DefaultSettings.VERSION_0_9_0_DEFAULT_SETTINGS)
                .singleMetavar(true)
                .defaultFormatWidth(defaultFormatWidth)
                .terminalWidthDetection(true)
                .build()
                .version("Mindcode/Schemacode command-line compiler, version " + Version.getVersion())
                .description("Mindcode/Schemacode command-line compiler.");

        parser.addArgument("-v", "--version")
                .help("show program's version number and exit")
                .action(Arguments.version()); // Use the version action

        parser.addArgument("--update-check")
                .help("perform an update check and exit")
                .action(updateCheckAction());

        parser.addArgument("--no-update-check")
                .help("do not perform periodic update check, do not announce new versions")
                .action(Arguments.storeTrue());

        Subparsers subparsers = parser.addSubparsers()
                .title("Actions")
                .description("Specifies the type of processing to be performed")
                .help("Type of processing")
                .metavar("ACTION")
                .dest("action");

        for (ToolAppAction action : ToolAppAction.values()) {
            Main.ACTION_PARSERS.put(action, action.appendSubparser(subparsers, inputFileType, defaults));
        }

        return parser;
    }

    static void handleCommandLine(ArgumentParser parser, String[] args) {
        try {
            Namespace arguments = parser.parseArgs(args);
            ToolAppAction.fromShortcut(arguments.get("action")).handle(arguments);
        } catch (ArgumentParserException e) {
            parser.handleError(e);
        } catch (ProcessingException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }

    private static ArgumentAction updateCheckAction() {
        return new ArgumentAction() {
            @Override
            public void run(ArgumentParser parser, Argument arg, Map<String, Object> attrs, String flag, Object value)  {
                UpdateChecker.checkForUpdates(true);
                System.exit(0);
            }

            @Override
            public void onAttach(Argument arg) {
            }

            @Override
            public boolean consumeArgument() {
                return false;
            }
        };
    }
}
