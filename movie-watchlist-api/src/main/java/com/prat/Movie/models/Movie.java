package com.prat.Movie.models;


public class Movie {
    private Long id;
    private String title;
    private String genre;
    private Integer rating;
    private boolean watched;

    public Movie(Long id, String title, String genre, Integer rating, boolean watched) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.watched = watched;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public boolean getWatched() {
        return watched;
    }

    public void setWatched(boolean watched) {
        this.watched = watched;
    }
}
