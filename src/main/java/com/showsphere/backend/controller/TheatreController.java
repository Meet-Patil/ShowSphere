package com.showsphere.backend.controller;

import com.showsphere.backend.dto.TheatreRequestDTO;
import com.showsphere.backend.dto.TheatreResponseDTO;
import com.showsphere.backend.service.TheatreService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theatres")
public class TheatreController {
    private final TheatreService theatreService;

    public TheatreController(TheatreService theatreService) {
        this.theatreService = theatreService;
    }

    @PostMapping
    public ResponseEntity<TheatreResponseDTO> addTheatre(@Valid  @RequestBody TheatreRequestDTO dto){
        return ResponseEntity.ok(theatreService.addTheatre(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TheatreResponseDTO> getTheatreById(@PathVariable Long id){
        return ResponseEntity.ok(theatreService.getTheatreById(id));
    }
    @GetMapping
    public ResponseEntity<List<TheatreResponseDTO>> getAllTheatres(){
        return ResponseEntity.ok(theatreService.getAllTheatres());
    }
    @GetMapping("/city/{city}")
    public ResponseEntity<List<TheatreResponseDTO>> getTheatresByCity(@PathVariable String city){
        return ResponseEntity.ok(theatreService.getTheatresByCity(city));
    }
    @GetMapping("/search")
    public ResponseEntity<List<TheatreResponseDTO>> searchTheatresByName(
            @RequestParam String name ){
        return ResponseEntity.ok(theatreService.searchTheatresByName(name));
    }
    @PutMapping("/{id}")
    public ResponseEntity<TheatreResponseDTO> updateTheatre(
            @PathVariable Long id ,
            @Valid @RequestBody TheatreRequestDTO dto){
        return ResponseEntity.ok(theatreService.updateTheatre(id,dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTheatre(@PathVariable Long id ){
        theatreService.deleteTheatre(id);
        return ResponseEntity.noContent().build();
    }

}
