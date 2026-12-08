package pl.gornik.ex3;

public record Book(
        String title,
        String author,
        int year,
        boolean borrowed) {}
