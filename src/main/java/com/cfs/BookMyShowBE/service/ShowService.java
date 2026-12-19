
package com.cfs.BookMyShowBE.service;

import com.cfs.BookMyShowBE.dto.ShowRequestDTO;
import com.cfs.BookMyShowBE.dto.ShowResponseDTO;
import com.cfs.BookMyShowBE.entity.Movie;
import com.cfs.BookMyShowBE.entity.Screen;
import com.cfs.BookMyShowBE.entity.Show;
import com.cfs.BookMyShowBE.mapper.ShowMapper;
import com.cfs.BookMyShowBE.repository.MovieRepository;
import com.cfs.BookMyShowBE.repository.ScreenRepository;
import com.cfs.BookMyShowBE.repository.ShowRepository;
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
