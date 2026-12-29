package com.cvr.moviesong.moviesong_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cvr.moviesong.moviesong_app.entity.Song;

public interface SongRepository extends JpaRepository<Song, Long> {
    List<Song> findByMovieId(Long movieId);
}