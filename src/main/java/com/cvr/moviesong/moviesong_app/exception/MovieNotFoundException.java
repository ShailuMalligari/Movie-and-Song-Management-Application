package com.cvr.moviesong.moviesong_app.exception;

public class MovieNotFoundException extends RuntimeException {
    public MovieNotFoundException(Long id) {
        super("Movie not found: " + id);
    }
}