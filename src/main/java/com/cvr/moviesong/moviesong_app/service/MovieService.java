package com.cvr.moviesong.moviesong_app.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cvr.moviesong.moviesong_app.entity.Movie;
import com.cvr.moviesong.moviesong_app.exception.MovieNotFoundException;
import com.cvr.moviesong.moviesong_app.repository.MovieRepository;

@Service
@Transactional
public class MovieService {

    private final MovieRepository movieRepo;

    public MovieService(MovieRepository movieRepo) {
        this.movieRepo = movieRepo;
    }

    public Movie create(Movie movie) {
        return movieRepo.save(movie);
    }

    @Transactional(readOnly = true)
    public List<Movie> findAll() {
        return movieRepo.findAll();
    }

    @Transactional(readOnly = true)
    public Movie findById(Long id) {
        return movieRepo.findById(id)
                .orElseThrow(() -> new MovieNotFoundException(id));
    }

    public void delete(Long id) {
        if (!movieRepo.existsById(id)) {
            throw new MovieNotFoundException(id);
        }
        movieRepo.deleteById(id);
        movieRepo.flush();
    }
}