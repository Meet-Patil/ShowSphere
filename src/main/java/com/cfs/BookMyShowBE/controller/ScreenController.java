
package com.cfs.BookMyShowBE.controller;

import com.cfs.BookMyShowBE.dto.ScreenRequestDTO;
import com.cfs.BookMyShowBE.dto.ScreenResponseDTO;
import com.cfs.BookMyShowBE.entity.Screen;
import com.cfs.BookMyShowBE.service.ScreenService;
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
    public ResponseEntity<ScreenResponseDTO> addScreen(@RequestBody ScreenRequestDTO screen) {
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
            @RequestBody ScreenRequestDTO screen) {
        return ResponseEntity.ok(screenService.updateScreen(id, screen));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteScreen(@PathVariable Long id) {
        screenService.deleteScreen(id);
        return ResponseEntity.noContent().build();
    }
}
