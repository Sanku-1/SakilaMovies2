package com.pluralsight;

public class Film {
    int filmId;
    String title;
    String description;
    int releaseYear;
    double length;

    public Film(int filmId, String title, String description, int releaseYear, double length) {
        this.filmId = filmId;
        this.title = title;
        this.description = description;
        this.releaseYear = releaseYear;
        this.length = length;
    }
}
