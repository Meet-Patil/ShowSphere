package com.showsphere.backend.controller;

import com.showsphere.backend.dto.ShowRequestDTO;
import com.showsphere.backend.dto.ShowResponseDTO;

import com.showsphere.backend.service.ShowService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shows")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @PostMapping
    public ResponseEntity<ShowResponseDTO> addShow(@Valid @RequestBody ShowRequestDTO show) {
        return ResponseEntity.ok(showService.addShow(show));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShowResponseDTO> getShowById(@PathVariable Long id) {
        return ResponseEntity.ok(showService.getShowById(id));
    }

    @GetMapping
    public ResponseEntity<List<ShowResponseDTO>> getAllShows() {
        return ResponseEntity.ok(showService.getAllShows());
    }

    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<ShowResponseDTO>> getShowsByMovieId(
            @PathVariable Long movieId) {
        return ResponseEntity.ok(showService.getShowsByMovieId(movieId));
    }

    @GetMapping("/screen/{screenId}")
    public ResponseEntity<List<ShowResponseDTO>> getShowsByScreenId(
            @PathVariable Long screenId) {
        return ResponseEntity.ok(showService.getShowsByScreenId(screenId));
    }

    @GetMapping("/movie/{movieId}/screen/{screenId}")
    public ResponseEntity<List<ShowResponseDTO>> getShowsByMovieAndScreen(
            @PathVariable Long movieId,
            @PathVariable Long screenId) {
        return ResponseEntity.ok(
                showService.getShowsByMovieAndScreen(movieId, screenId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ShowResponseDTO> updateShow(
            @PathVariable Long id,
            @Valid @RequestBody ShowRequestDTO show) {
        return ResponseEntity.ok(showService.updateShow(id, show));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShow(@PathVariable Long id) {
        showService.deleteShow(id);
        return ResponseEntity.noContent().build();
    }
}
