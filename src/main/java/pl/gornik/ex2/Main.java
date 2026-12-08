package pl.gornik.ex2;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;

public class Main {
    static void main() {
        try {
            task1();
            task2();
            task3();
            task4();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void task1() throws IOException {
        var path = Path.of("src/main/resources/ex2/note.txt");
        var text = Files.readAllLines(path, StandardCharsets.UTF_8);

        System.out.println("\nZadanie 1");
        text.forEach(System.out::println);

        var newPath = Path.of("src/main/resources/ex2/note-overriten.txt");
        Files.write(newPath, text, StandardCharsets.UTF_8);
    }

    private static void task2() throws IOException {
        var path = Path.of("src/main/resources/ex2/logs");
        Files.createDirectories(path);

        var logs = path.resolve("logs.txt");
        var line = "Uruchomiono: " + LocalDateTime.now();

        Files.writeString(
                logs,
                line,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);

        System.out.println("\nZadanie 2");
        System.out.println(Files.readString(logs));
    }

    private static void task3() throws IOException {
        var source = Path.of("src/main/resources/ex2/note.txt");
        var target = Path.of("src/main/resources/ex2/note-copy.txt");

        Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);

        var size = Files.size(target);
        System.out.println("\nZadanie 3");
        System.out.println("Rozmiar pliku: " + size + " bajtów");
    }

    private static void task4() throws IOException {
        var source = Path.of("src/main/resources/ex2/note.txt");
        var target = Path.of("src/main/resources/ex2/note-result.txt");

        try (var stream = Files.lines(source)) {
            var lines = stream
                    .map(l -> l.replaceAll("[^a-zA-Z]", ""))
                    .filter(l -> !l.isBlank())
                    .map(String::toUpperCase)
                    .toList();

            Files.write(target, lines, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println("\nZadanie 4");
        System.out.println(Files.readString(target));
    }
}
