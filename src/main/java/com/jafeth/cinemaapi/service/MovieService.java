package com.jafeth.cinemaapi.service;

import com.jafeth.cinemaapi.entity.Movie;
import com.jafeth.cinemaapi.exception.ResourceNotFoundException;
import com.jafeth.cinemaapi.repository.MovieRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private static final Logger logger = LoggerFactory.getLogger(MovieService.class);
    private final MovieRepository movieRepository;

    //Constructor injection av repository
    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Movie getMovieById(Long movieId) {
        return movieRepository.findById(movieId)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id " + movieId));
    }

    // Skapar ny film
    public Movie createMovie(Movie movie) {
        Movie saved = movieRepository.save(movie);
        logger.info("admin created movie {}", saved.getTitle());
        return saved;
    }

    // Tar bort film
    public void deleteMovie(Long movieId) {
        Movie movie = getMovieById(movieId);
        movieRepository.delete(movie);
        logger.info("admin deleted movie {}", movie.getTitle());
    }

    // Uppdaterar filmens information
    public Movie updateMovie(Long movieId, Movie updatedMovie) {

        Movie existing = getMovieById(movieId);

        existing.setTitle(updatedMovie.getTitle());
        existing.setGenre(updatedMovie.getGenre());
        existing.setLength(updatedMovie.getLength());
        existing.setAgeLimit(updatedMovie.getAgeLimit());

        return movieRepository.save(existing);
    }
}