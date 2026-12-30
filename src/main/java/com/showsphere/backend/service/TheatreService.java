package com.showsphere.backend.service;

import com.showsphere.backend.dto.TheatreRequestDTO;
import com.showsphere.backend.dto.TheatreResponseDTO;
import com.showsphere.backend.entity.Theatre;
import com.showsphere.backend.exception.ResourceNotFoundException;
import com.showsphere.backend.mapper.TheatreMapper;
import com.showsphere.backend.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheatreService {

    private final TheatreRepository theatreRepository;

    public TheatreService(TheatreRepository theatreRepository) {
        this.theatreRepository = theatreRepository;
    }

    //1.Add Theatre
    public TheatreResponseDTO addTheatre(TheatreRequestDTO dto){
        Theatre theatre = TheatreMapper.toEntity(dto);
        Theatre savedTheatre= theatreRepository.save(theatre);
        return TheatreMapper.toResponseDTO(savedTheatre);
    }
    //2.Get Theatre by ID
    public TheatreResponseDTO getTheatreById(Long id) {
        Theatre theatre = theatreRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Theatre not found with id: " + id));

        return TheatreMapper.toResponseDTO(theatre);
    }
    //3.Get All Theatres
    public List<TheatreResponseDTO> getAllTheatres(){
        return theatreRepository.findAll().stream().map(TheatreMapper::toResponseDTO).toList();
    }
    //4.Get Theatres By City
    public  List<TheatreResponseDTO> getTheatresByCity(String city){
        return theatreRepository.findByCityIgnoreCase(city).stream().map(TheatreMapper::toResponseDTO).toList();
    }
    //5.Search Theatre By Name
    public List<TheatreResponseDTO> searchTheatresByName(String name){
        return theatreRepository.findByNameContainingIgnoreCase(name).stream().map(TheatreMapper::toResponseDTO).toList();
    }
    // 6. Update Theatre
    public TheatreResponseDTO updateTheatre(Long id, TheatreRequestDTO updatedTheatre) {
        Theatre existingTheatre = theatreRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Theatre not found with id: " + id));

        existingTheatre.setName(updatedTheatre.getName());
        existingTheatre.setAddress(updatedTheatre.getAddress());
        existingTheatre.setCity(updatedTheatre.getCity());
        existingTheatre.setState(updatedTheatre.getState());
        existingTheatre.setPincode(updatedTheatre.getPincode());

        Theatre savedTheatre = theatreRepository.save(existingTheatre);

        return TheatreMapper.toResponseDTO(savedTheatre);
    }

    // 7. Delete Theatre
    public void deleteTheatre(Long id) {
        Theatre theatre = theatreRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Theatre not found with id: " + id));

        theatreRepository.delete(theatre);
    }
}
