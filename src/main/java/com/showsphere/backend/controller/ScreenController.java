
package com.showsphere.backend.controller;

import com.showsphere.backend.dto.ScreenRequestDTO;
import com.showsphere.backend.dto.ScreenResponseDTO;
import com.showsphere.backend.service.ScreenService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/screens")
public class ScreenController {

    private final ScreenService screenService;

    public ScreenController(ScreenService screenService) {
        this.screenService = screenService;
    }

    @PostMapping
    public ResponseEntity<ScreenResponseDTO> addScreen(@Valid @RequestBody ScreenRequestDTO screen) {
        return ResponseEntity.ok(screenService.addScreen(screen));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScreenResponseDTO> getScreenById(@PathVariable Long id) {
        return  ResponseEntity.ok(screenService.getScreenById(id)) ;
    }

    @GetMapping
    public ResponseEntity<List<ScreenResponseDTO>> getAllScreens() {
        return ResponseEntity.ok(screenService.getAllScreens());
    }

    @GetMapping("/theatre/{theatreId}")
    public ResponseEntity<List<ScreenResponseDTO>> getScreensByTheatreId(
            @PathVariable Long theatreId) {
        return ResponseEntity.ok(screenService.getScreensByTheatreId(theatreId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ScreenResponseDTO> updateScreen(
            @PathVariable Long id,
            @Valid @RequestBody ScreenRequestDTO screen) {
        return ResponseEntity.ok(screenService.updateScreen(id, screen));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteScreen(@PathVariable Long id) {
        screenService.deleteScreen(id);
        return ResponseEntity.noContent().build();
    }
}
