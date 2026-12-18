package com.prat.Movie.services;

import com.prat.Movie.models.Movie;
import com.prat.Movie.repository.MovieRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository)
    {
        this.movieRepository=movieRepository;
    }
    public List<Movie> getAll(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            return movieRepository.findAll();
        }
        return movieRepository.findByGenre(genre);
    }

    public Movie getById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Movie not found with id " + id));
    }



    public Movie create(Movie movie) {
        validateRating(movie.getRating());     // 1. validate first
        movie.setWatched(false);               // 2. business rule
        return movieRepository.save(movie);    // 3. save
    }

    public Movie update(Long id, Movie updated) {
        Movie existing = getById(id);          // 404 if missing
        validateRating(updated.getRating());   // 400 BEFORE any changes
        existing.setTitle(updated.getTitle());
        existing.setGenre(updated.getGenre());
        existing.setRating(updated.getRating());
        return existing;                       // no setWatched here
    }


    public void delete(Long id) {
        if (!movieRepository.deleteById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found with id " + id);
        }
    }
    public void markWatched(Long id)
    {
        Movie movie = getById(id);
        movie.setWatched(true);
    }
    private void validateRating(Integer rating) {      // Integer, not int
        if (rating == null || rating < 1 || rating > 10) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Rating must be between 1 and 10");
        }
    }
}
