package de.martelo.aoc;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class AocInput {

    private static final Path CACHE_DIR = Paths.get("target", "aoc-inputs");
    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    public static Path get(int year, int day) throws IOException {
        String session = System.getenv("AOC_SESSION");
        if (session == null || session.isBlank()) {
            session = System.getProperty("aoc.session");
        }
        if (session == null || session.isBlank()) {
            throw new IllegalStateException(
                    "AOC_SESSION environment variable or aoc.session system property must be set");
        }

        Path cacheFile = CACHE_DIR.resolve(String.valueOf(year)).resolve("day" + day + ".txt");
        if (Files.exists(cacheFile)) {
            return cacheFile;
        }

        Files.createDirectories(cacheFile.getParent());

        String url = String.format("https://adventofcode.com/%d/day/%d/input", year, day);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Cookie", "session=" + session)
                .header("User-Agent", "https://github.com/martelo11/advent-of-code")
                .timeout(Duration.ofSeconds(15))
                .GET()
                .build();

        Path tempFile = Files.createTempFile(cacheFile.getParent(), "aoc-input-", ".tmp");
        try {
            HttpResponse<Path> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofFile(tempFile));
            if (response.statusCode() != 200) {
                throw new IOException("Failed to fetch input from " + url + ": HTTP " + response.statusCode());
            }
            Files.move(tempFile, cacheFile, StandardCopyOption.REPLACE_EXISTING);
            return cacheFile;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("Interrupted while fetching input from " + url, e);
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }
}
