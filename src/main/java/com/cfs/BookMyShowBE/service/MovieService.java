package com.cfs.BookMyShowBE.service;

import com.cfs.BookMyShowBE.dto.MovieRequestDTO;
import com.cfs.BookMyShowBE.dto.MovieResponseDTO;
import com.cfs.BookMyShowBE.entity.Movie;
import com.cfs.BookMyShowBE.mapper.MovieMapper;
import com.cfs.BookMyShowBE.repository.MovieRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }
    // 1. add movie
    public MovieResponseDTO addMovie(MovieRequestDTO dto){
        Movie movie= MovieMapper.toEntity(dto);
        Movie savedMovie=movieRepository.save(movie);
        return MovieMapper.toResponseDTO(savedMovie);
    }
    //2.Get movie by ID
    public MovieResponseDTO getMovieById(Long id){
        Movie movie= movieRepository.findById(id).
                orElseThrow(()->new RuntimeException("Movie not found"));
        return  MovieMapper.toResponseDTO(movie);
    }
    //3.Get All movies
    public List<MovieResponseDTO> getAllMovies(){
        return movieRepository.findAll().stream().map(MovieMapper::toResponseDTO).toList();
    }
    //4.Search Movie BY Title
    public List<MovieResponseDTO> searchMovieByTitle(String title){
        return movieRepository.findByTitleContainingIgnoreCase(title)
                .stream().map(MovieMapper::toResponseDTO).toList();
    }
    //5.Get Movies By Genre
    public  List<MovieResponseDTO> getMoviesByGenre(String genre){
        return movieRepository.findByGenreIgnoreCase(genre)
                .stream().map(MovieMapper::toResponseDTO).toList();
    }

    // 6.Get Movies By Language
    public List<MovieResponseDTO> getMoviesByLanguage(String language){
        return movieRepository.findByLanguageIgnoreCase(language)
                .stream().map(MovieMapper::toResponseDTO).toList();
    }

    //7.update movie
    public MovieResponseDTO updateMovie(Long id , MovieRequestDTO updatedMovie){
        Movie existingMovie = movieRepository.findById(id).orElseThrow(()->new RuntimeException("Movie not found"));

        existingMovie.setTitle(updatedMovie.getTitle());
        existingMovie.setDescription(updatedMovie.getDescription());
        existingMovie.setLanguage(updatedMovie.getLanguage());
        existingMovie.setGenre(updatedMovie.getGenre());
        existingMovie.setDuration(updatedMovie.getDuration());
        existingMovie.setReleaseDate(updatedMovie.getReleaseDate());
        existingMovie.setPosterUrl(updatedMovie.getPosterUrl());

        Movie udatedMovie=movieRepository.save(existingMovie);

        return MovieMapper.toResponseDTO(udatedMovie);
    }
    //8.Delete movie
    public void deleteMovie(Long id){
        Movie movie= movieRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Movie not found"));
        movieRepository.delete(movie);
    }
}

