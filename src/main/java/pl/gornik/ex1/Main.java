package pl.gornik.ex1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    static void main() {
        try (var scanner = new Scanner(new File("src/main/resources/ex1/note.txt"))) {
            var text = new StringBuilder();
            while (scanner.hasNext()) {
                var line = scanner.nextLine();
                text.append(line).append("\n");
            }

            System.out.println(text);
            System.out.println(countDigits(text.toString()));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private static int countDigits(String text) {
        var count = 0;
        for (var ch : text.toCharArray()) {
            if (Character.isDigit(ch)) {
                count++;
            }
        }

        return count;
    }
}
