package com.cvr.moviesong.moviesong_app.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.cvr.moviesong.moviesong_app.entity.Movie;
import com.cvr.moviesong.moviesong_app.entity.Song;
import com.cvr.moviesong.moviesong_app.exception.MovieNotFoundException;
import com.cvr.moviesong.moviesong_app.exception.SongNotFoundException;
import com.cvr.moviesong.moviesong_app.repository.MovieRepository;
import com.cvr.moviesong.moviesong_app.repository.SongRepository;

@Service
@Transactional
public class SongService {

    private final SongRepository songRepo;
    private final MovieRepository movieRepo;

    public SongService(SongRepository songRepo, MovieRepository movieRepo) {
        this.songRepo = songRepo;
        this.movieRepo = movieRepo;
    }

    public Song create(Song song) {
        Movie movie = getValidMovie(song.getMovie());
        song.setMovie(movie);
        return songRepo.save(song);
    }

    @Transactional(readOnly = true)
    public List<Song> findAll(Long movieId) {
        if (movieId != null) {
            return songRepo.findByMovieId(movieId);
        }
        return songRepo.findAll();
    }

    @Transactional(readOnly = true)
    public Song findById(Long id) {
        return songRepo.findById(id)
                .orElseThrow(() -> new SongNotFoundException(id));
    }

    public Song update(Long id, Song req) {
        Song existing = findById(id);
        Movie movie = getValidMovie(req.getMovie());

        existing.setTitle(req.getTitle());
        existing.setSinger(req.getSinger());
        existing.setMovie(movie);

        return songRepo.save(existing);
    }

    public void delete(Long id) {
        if (!songRepo.existsById(id)) {
            throw new SongNotFoundException(id);
        }
        songRepo.deleteById(id);
    }

    private Movie getValidMovie(Movie movieReq) {
        if (movieReq == null || movieReq.getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Movie id is required");
        }
        Long movieId = movieReq.getId();
        return movieRepo.findById(movieId)
                .orElseThrow(() -> new MovieNotFoundException(movieId));
    }
}