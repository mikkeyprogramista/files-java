package pl.gornik.ex3;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class Main {
    static void main() {
        Path path = Path.of("src/main/resources/ex3/books.json");
        ObjectMapper mapper = JsonMapper.builder()
                .enable(SerializationFeature.INDENT_OUTPUT)
                .build();

        List<Book> books = List.of(
                new Book("Lalka", "Bolesław Prus", 1890, true),
                new Book("Potop", "Henryk Sienkiewicz", 1896, false),
                new Book("Zbrodnia i kara", "Fiodor Dostojewski", 1866, false));

        try {
            saveBooksAsJSON(books, path, mapper);
            System.out.println("\nZadanie - zapisano plik JSON: " + Files.readString(path));

            System.out.println("\n Wczytane obiekty z JSON:");
            List<Book> booksFromJSON = readBooksFromJSON(path, mapper);
            booksFromJSON.forEach(System.out::println);

            Path booksFile = Path.of("src/main/resources/ex3/books.txt");
            System.out.println("\nZapis obiektów do pliku: " + booksFile.getFileName());
            writeBooksToFile(booksFile, books);

            System.out.println("\nOdczyt obiektów z pliku:");
            readBooksFromFile(booksFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void saveBooksAsJSON(
            List<Book> books,
            Path path,
            ObjectMapper mapper)
            throws IOException {
        String json = mapper.writeValueAsString(books);
        Files.writeString(path, json, StandardCharsets.UTF_8);
    }

    private static List<Book> readBooksFromJSON(
            Path path,
            ObjectMapper mapper)
            throws IOException {
       String json = Files.readString(path, StandardCharsets.UTF_8);
       return mapper.readValue(json, new TypeReference<List<Book>>() {});
    }

    private static void writeBooksToFile(
            Path path,
            List<Book> books)
            throws IOException {
        List<String> lines = books.stream()
                .map(b -> new StringBuilder()
                        .append(b.title()).append(", ")
                        .append(b.author()).append(", ")
                        .append(b.year()).append(", ")
                        .append(b.borrowed())
                        .toString())
                .toList();
        Files.write(path, lines, StandardCharsets.UTF_8, StandardOpenOption.CREATE);
    }

    private static void readBooksFromFile(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        List<Book> books = lines.stream()
                .map(l -> {
                    String[] fields = l.split(", ");
                    return new Book(fields[0], fields[1], Integer.parseInt(fields[2]), Boolean.parseBoolean(fields[3]));
                })
                .toList();
        books.forEach(System.out::println);
    }
}
