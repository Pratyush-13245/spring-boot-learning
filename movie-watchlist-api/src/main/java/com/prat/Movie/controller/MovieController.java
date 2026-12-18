package com.prat.Movie.controller;

import com.prat.Movie.models.Movie;
import com.prat.Movie.services.MovieService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")          // every method below starts with /movies

public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService)
    {
        this.movieService = movieService;
    }
    @GetMapping
    public List<Movie> getAllMovies(@RequestParam(required = false) String genre) {
        return movieService.getAll(genre);
    }

    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable Long id) {
        return movieService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Movie createMovie(@RequestBody Movie movie) {
        return movieService.create(movie);
    }

    @PutMapping("/{id}")
    public Movie updateMovie(@PathVariable Long id, @RequestBody Movie updated) {
        return movieService.update(id, updated);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMovie(@PathVariable Long id) {
        movieService.delete(id);
    }

    @PatchMapping("/{id}/watched")
    public void markWatched(@PathVariable Long id)
    {
        movieService.markWatched(id);
    }
}
