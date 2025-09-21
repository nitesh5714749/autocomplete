package org.example;

public class Movie {
    private String id;
    private String title;
    private String year;
    private String runtime;
    private String genres;

    public Movie(String id, String title, String year, String runtime) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.runtime = runtime;
        //this.genres = genres;
    }

    // getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getYear() { return year; }
    public String getRuntime() { return runtime; }
    //public String getGenres() { return genres; }
}
