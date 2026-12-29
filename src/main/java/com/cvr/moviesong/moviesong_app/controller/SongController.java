package com.cvr.moviesong.moviesong_app.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.cvr.moviesong.moviesong_app.entity.Song;
import com.cvr.moviesong.moviesong_app.service.SongService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/songs")
public class SongController {

    private final SongService songService;

    public SongController(SongService songService) {
        this.songService = songService;
    }

    @PostMapping
    public ResponseEntity<Song> create(@Valid @RequestBody Song song) {
        Song saved = songService.create(song);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<Song>> getAll(@RequestParam(required = false) Long movieId) {
        return ResponseEntity.ok(songService.findAll(movieId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Song> getById(@PathVariable Long id) {
        return ResponseEntity.ok(songService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Song> update(@PathVariable Long id, @Valid @RequestBody Song song) {
        return ResponseEntity.ok(songService.update(id, song));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        songService.delete(id);
        return ResponseEntity.noContent().build();
    }
}