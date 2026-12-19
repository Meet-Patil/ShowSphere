
package com.cfs.BookMyShowBE.service;

import com.cfs.BookMyShowBE.dto.ScreenRequestDTO;
import com.cfs.BookMyShowBE.dto.ScreenResponseDTO;
import com.cfs.BookMyShowBE.entity.Screen;
import com.cfs.BookMyShowBE.entity.Theatre;
import com.cfs.BookMyShowBE.mapper.ScreenMapper;
import com.cfs.BookMyShowBE.repository.ScreenRepository;
import com.cfs.BookMyShowBE.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
        Screen screen= ScreenMapper.toEntity(dto);
        Theatre theatre = theatreRepository.findById(dto.getTheatreId())
                .orElseThrow(()->new RuntimeException("Theater not found"));
        screen.setTheatre(theatre);
        Screen  saveScreen = screenRepository.save(screen);
        return ScreenMapper.toResponseDTO(saveScreen);}

    // 2. Get Screen By ID
    public ScreenResponseDTO  getScreenById(Long id) {
        Screen screen=  screenRepository.findById(id)
                .orElseThrow(()->new RuntimeException("User not found"));
        return  ScreenMapper.toResponseDTO(screen);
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
                .orElseThrow(() -> new RuntimeException("Screen not found"));
        Theatre theatre = theatreRepository.findById(updatedScreen.getTheatreId())
                .orElseThrow(() -> new RuntimeException("Theatre not found"));

        existingScreen.setName(updatedScreen.getName());
        existingScreen.setTotalSeats(updatedScreen.getTotalSeats());
        existingScreen.setTheatre(theatre);

        Screen savedScreen = screenRepository.save(existingScreen);
        return ScreenMapper.toResponseDTO(savedScreen);
    }


    // 6. Delete Screen
    public void deleteScreen(Long id) {
        Screen screen = screenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Screen not found"));

        screenRepository.delete(screen);
    }
}
