
package com.showsphere.backend.service;

import com.showsphere.backend.dto.ShowRequestDTO;
import com.showsphere.backend.dto.ShowResponseDTO;
import com.showsphere.backend.entity.Movie;
import com.showsphere.backend.entity.Screen;
import com.showsphere.backend.entity.Show;
import com.showsphere.backend.mapper.ShowMapper;
import com.showsphere.backend.repository.MovieRepository;
import com.showsphere.backend.repository.ScreenRepository;
import com.showsphere.backend.repository.ShowRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowService {

    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final ScreenRepository screenRepository;

    public ShowService(ShowRepository showRepository, MovieRepository movieRepository, ScreenRepository screenRepository) {
        this.showRepository = showRepository;
        this.movieRepository = movieRepository;
        this.screenRepository = screenRepository;
    }

    // 1. Add Show
    public ShowResponseDTO addShow(ShowRequestDTO dto) {
        Show show= ShowMapper.toEntity(dto);
        Screen screen=screenRepository.findById(dto.getScreenId())
                .orElseThrow(()->new RuntimeException("Screen Not Found"));
        Movie movie = movieRepository.findById(dto.getMovieId())
                .orElseThrow(() -> new RuntimeException("Movie not found"));
        show.setMovie(movie);
        show.setScreen(screen);
        Show savedShow= showRepository.save(show);
        return ShowMapper.toResponseDTO(savedShow);
    }

    // 2. Get Show By ID
    public ShowResponseDTO getShowById(Long id) {
        Show show= showRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Show not Found"));
        return ShowMapper.toResponseDTO(show);
    }

    // 3. Get All Shows
    public List<ShowResponseDTO> getAllShows() {
        return showRepository.findAll().stream()
                .map(ShowMapper::toResponseDTO).toList();
    }

    // 4. Get Shows By Movie ID
    public List<ShowResponseDTO> getShowsByMovieId(Long movieId) {
        return showRepository.findByMovieId(movieId).stream()
                .map(ShowMapper::toResponseDTO).toList();
    }

    // 5. Get Shows By Screen ID
    public List<ShowResponseDTO> getShowsByScreenId(Long screenId) {
        return showRepository.findByScreenId(screenId).stream()
                .map(ShowMapper::toResponseDTO).toList();
    }

    // 6. Get Shows By Movie And Screen
    public List<ShowResponseDTO> getShowsByMovieAndScreen(Long movieId, Long screenId) {
        return showRepository.findByMovieIdAndScreenId(movieId, screenId).stream()
                .map(ShowMapper::toResponseDTO).toList();
    }

    // 7. Update Show
    public ShowResponseDTO updateShow(Long id, ShowRequestDTO dto) {
        Show existingShow = showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Show not found"));
        Movie movie = movieRepository.findById(dto.getMovieId())
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        Screen screen = screenRepository.findById(dto.getScreenId())
                .orElseThrow(() -> new RuntimeException("Screen not found"));

        existingShow.setMovie(movie);
        existingShow.setScreen(screen);
        existingShow.setStartTime(dto.getStartTime());
        existingShow.setEndTime(dto.getEndTime());
        existingShow.setTicketPrice(dto.getTicketPrice());

        Show show= showRepository.save(existingShow);
        return ShowMapper.toResponseDTO(show);
    }

    // 8. Delete Show
    public void deleteShow(Long id) {
        Show show = showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        showRepository.delete(show);
    }
}
