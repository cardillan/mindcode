package io.github.cardillan.mindcode.toolapp.updates;

import dev.dirs.ProjectDirectories;
import io.github.cardillan.mindcode.Version;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Comparator;
import java.util.prefs.Preferences;

@NullMarked
public class UpdateChecker {
    private static final String URL = "https://mindcode.herokuapp.com/api/releases/check";

    private static final Preferences PREFS = Preferences.userNodeForPackage(UpdateChecker.class);
    private static final String KEY_NEXT_UPDATE = "next_update";

    public static void checkForUpdates(boolean force) {
        Path cachedFilePath = getCachedReleaseFile(force);
        if (cachedFilePath == null) return;

        if (force) {
            try {
                updateReleases(cachedFilePath);
                System.out.println(generateMessage(cachedFilePath, true));
            } catch (Exception e) {
                System.err.println("Error downloading release information: " + e.getMessage());
            }
        } else {
            System.out.println(generateMessage(cachedFilePath, false));

            long nextUpdateCheckTime = PREFS.getLong(KEY_NEXT_UPDATE, 0);
            if (System.currentTimeMillis() > nextUpdateCheckTime) {
                // Check again in two hours
                PREFS.putLong(KEY_NEXT_UPDATE, System.currentTimeMillis() + 2 * 3_600_000);
                Thread thread = new Thread(() -> updateReleases(cachedFilePath), "update-checker");
                thread.setDaemon(true);
                thread.start();
            }
        }
    }

    private static @Nullable Path getCachedReleaseFile(boolean showErrors) {
        ProjectDirectories dirs = ProjectDirectories.from(null, "cardillan", "mindcode");
        if (dirs.cacheDir == null || dirs.cacheDir.isEmpty()) {
            if (showErrors) System.err.println("Cannot locate cache directory.");
            return null;
        }

        try {
            Files.createDirectories(Path.of(dirs.cacheDir));
            return Path.of(dirs.cacheDir, "releases.json");
        } catch (IOException e) {
            if (showErrors) System.err.println("Cannot create cache directory '" + dirs.cacheDir + "':" + e.getMessage());
            return null;
        }
    }

    private static String getIdentification() {
        String suffix = System.getenv("MINDCODE_IDENTIFICATION");
        return suffix == null
                ? Version.getVersion()
                : Version.getVersion() + "-" + suffix.substring(0, Math.min(suffix.length(), 10));
    }

    private static void updateReleases(Path cachedFilePath) {
        HttpURLConnection connection = null;

        try {
            connection = (HttpURLConnection) URI.create(URL).toURL().openConnection();
            connection.setRequestMethod("POST");
            connection.setConnectTimeout(3_000);
            connection.setReadTimeout(5_000);
            connection.setDoOutput(true);
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setRequestProperty("Accept", "application/json");

            String requestBody = """
                            {"version":"%s"}
                            """.formatted(getIdentification());

            try (OutputStream out = connection.getOutputStream()) {
                out.write(requestBody.getBytes(StandardCharsets.UTF_8));
            }

            int status = connection.getResponseCode();

            if (status == HttpURLConnection.HTTP_OK) {
                try (InputStream in = connection.getInputStream()) {
                    Files.createDirectories(cachedFilePath.getParent());
                    Files.copy(in, cachedFilePath, StandardCopyOption.REPLACE_EXISTING);
                }

                // Success: reschedule the next attempt at twelve hours from now
                PREFS.putLong(KEY_NEXT_UPDATE, System.currentTimeMillis() + 12 * 3_600_000);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    private static String generateMessage(Path cachedFilePath, boolean forced) {
        String notFound = forced ? "No new versions available." : "";
        try {
            Releases releases = Releases.read(cachedFilePath);

            Release latest = releases.latest();
            if (latest != null) {
                Version current = Version.getVersionObject();
                return releases.stream()
                        .filter(r -> r.version().compareTo(current) > 0)
                        .map(Release::importance)
                        .max(Comparator.naturalOrder())
                        .map(importance -> createMessage(importance, current, latest.version()))
                        .orElse(notFound);
            }
        } catch (IOException e) {
            if (forced) {
                System.err.println("Error reading file " + cachedFilePath + ": " + e.getMessage());
            }
        }

        return notFound;
    }

    private static String createMessage(ReleaseImportance importance, Version current, Version latest) {
        String message = switch (importance) {
            case OPTIONAL -> """
                    A new version of Mindcode is available: %s (current: %s).
                    """;
            case RECOMMENDED -> """
                    A new version of Mindcode is available: %s (current: %s).
                    
                    Updating is recommended. This release includes improvements and bug fixes.
                    """;
            case CRITICAL -> """
                    IMPORTANT: A critical Mindcode update is available!
                    
                    Current version: %2$s
                    Latest version:  %1$s
                    
                    This update fixes a critical issue. Please upgrade as soon as possible.
                    """;
        };
        return message.formatted(latest, current);
    }
}
