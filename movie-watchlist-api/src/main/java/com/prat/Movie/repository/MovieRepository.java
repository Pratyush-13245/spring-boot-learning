package com.prat.Movie.repository;

import com.prat.Movie.models.Movie;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class MovieRepository {
    private final List<Movie> movies = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(3);

    public MovieRepository()
    {
        movies.add(new Movie(1L,"Gadar","Action",9,false));
        movies.add(new Movie(2L,"Aashiqi","Romantic",2,true));
    }
    public List<Movie> findAll()
    {
        return List.copyOf(movies);
    }
    public Optional<Movie> findById(Long id) {
        return movies.stream().filter(movie -> movie.getId().equals(id)).findFirst();
    }
    public Movie save(Movie movie)
    {
        movie.setId(nextId.getAndIncrement());
        movies.add(movie);
        return movie;
    }
    public boolean deleteById(Long id)
    {
        return movies.removeIf(movie -> movie.getId().equals(id));

    }

    public List<Movie> findByGenre(String genre)
    {
        return movies.stream().filter(movie -> genre.equalsIgnoreCase(movie.getGenre())).toList();
    }
}
