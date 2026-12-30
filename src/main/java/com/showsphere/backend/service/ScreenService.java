
package com.showsphere.backend.service;

import com.showsphere.backend.dto.ScreenRequestDTO;
import com.showsphere.backend.dto.ScreenResponseDTO;
import com.showsphere.backend.entity.Screen;
import com.showsphere.backend.entity.Theatre;
import com.showsphere.backend.exception.ResourceNotFoundException;
import com.showsphere.backend.mapper.ScreenMapper;
import com.showsphere.backend.repository.ScreenRepository;
import com.showsphere.backend.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScreenService {

    private final ScreenRepository screenRepository;
    private final TheatreRepository theatreRepository;


    public ScreenService(ScreenRepository screenRepository, TheatreRepository theatreRepository) {
        this.screenRepository = screenRepository;
        this.theatreRepository = theatreRepository;
    }

    // 1. Add Screen
    public ScreenResponseDTO addScreen(ScreenRequestDTO dto) {
        Theatre theatre = theatreRepository.findById(dto.getTheatreId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Theatre not found with id: " + dto.getTheatreId()));

        Screen screen = ScreenMapper.toEntity(dto);
        screen.setTheatre(theatre);

        Screen savedScreen = screenRepository.save(screen);

        return ScreenMapper.toResponseDTO(savedScreen);
    }

    // 2. Get Screen By ID
    public ScreenResponseDTO getScreenById(Long id) {
        Screen screen = screenRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Screen not found with id: " + id));

        return ScreenMapper.toResponseDTO(screen);
    }

    // 3. Get All Screens
    public List<ScreenResponseDTO> getAllScreens() {
        return screenRepository.findAll()
                .stream()
                .map(ScreenMapper::toResponseDTO)
                .toList();
    }

    // 4. Get Screens By Theatre ID
    public List<ScreenResponseDTO> getScreensByTheatreId(Long theatreId) {
        return screenRepository.findByTheatreId(theatreId).stream()
                .map(ScreenMapper::toResponseDTO)
                .toList();
    }

    // 5. Update Screen
    public ScreenResponseDTO updateScreen(Long id, ScreenRequestDTO updatedScreen) {
        Screen existingScreen = screenRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Screen not found with id: " + id));

        Theatre theatre = theatreRepository.findById(updatedScreen.getTheatreId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Theatre not found with id: " + updatedScreen.getTheatreId()));

        existingScreen.setName(updatedScreen.getName());
        existingScreen.setTotalSeats(updatedScreen.getTotalSeats());
        existingScreen.setTheatre(theatre);

        Screen savedScreen = screenRepository.save(existingScreen);

        return ScreenMapper.toResponseDTO(savedScreen);
    }


    // 6. Delete Screen
    public void deleteScreen(Long id) {
        Screen screen = screenRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Screen not found with id: " + id));

        screenRepository.delete(screen);
    }
}
