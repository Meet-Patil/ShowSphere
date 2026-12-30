package com.showsphere.backend.controller;

import com.showsphere.backend.dto.MovieRequestDTO;
import com.showsphere.backend.dto.MovieResponseDTO;
import com.showsphere.backend.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // 1. Add Movie
    @PostMapping
    public ResponseEntity<MovieResponseDTO> addMovie(@Valid  @RequestBody MovieRequestDTO movie) {
        return ResponseEntity.ok(movieService.addMovie(movie));
    }

    // 2. Get Movie By ID
    @GetMapping("/{id}")
    public ResponseEntity<MovieResponseDTO> getMovieById(@PathVariable Long id) {
        return ResponseEntity.ok(movieService.getMovieById(id));
    }

    // 3. Get All Movies
    @GetMapping
    public ResponseEntity<List<MovieResponseDTO>> getAllMovies() {
        return ResponseEntity.ok(movieService.getAllMovies());
    }

    // 4. Search Movies By Title
    @GetMapping("/search")
    public ResponseEntity<List<MovieResponseDTO>> searchMoviesByTitle(
            @RequestParam String title) {
        return ResponseEntity.ok(movieService.searchMovieByTitle(title));
    }

    // 5. Get Movies By Genre
    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<MovieResponseDTO>> getMoviesByGenre(
            @PathVariable String genre) {
        return ResponseEntity.ok(movieService.getMoviesByGenre(genre));
    }

    // 6. Get Movies By Language
    @GetMapping("/language/{language}")
    public ResponseEntity<List<MovieResponseDTO>> getMoviesByLanguage(
            @PathVariable String language) {
        return ResponseEntity.ok(movieService.getMoviesByLanguage(language));
    }

    // 7. Update Movie
    @PutMapping("/{id}")
    public ResponseEntity<MovieResponseDTO> updateMovie(
            @PathVariable Long id,
            @Valid @RequestBody MovieRequestDTO dto) {
        return ResponseEntity.ok(movieService.updateMovie(id, dto));
    }

    // 8. Delete Movie
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
        return ResponseEntity.noContent().build();
    }
}
