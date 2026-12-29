package com.cvr.moviesong.moviesong_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cvr.moviesong.moviesong_app.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}