package com.cvr.moviesong.moviesong_app.exception;

public class SongNotFoundException extends RuntimeException {
    public SongNotFoundException(Long id) {
        super("Song not found: " + id);
    }
}