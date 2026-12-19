package com.cfs.BookMyShowBE.mapper;

import com.cfs.BookMyShowBE.dto.MovieRequestDTO;
import com.cfs.BookMyShowBE.dto.MovieResponseDTO;
import com.cfs.BookMyShowBE.entity.Movie;

public class MovieMapper {

    public static Movie toEntity(MovieRequestDTO dto){
        Movie movie= new Movie();
        movie.setTitle(dto.getTitle());
        movie.setDescription(dto.getDescription());
        movie.setLanguage(dto.getLanguage());
        movie.setGenre(dto.getGenre());
        movie.setDuration(dto.getDuration());
        movie.setReleaseDate(dto.getReleaseDate());
        movie.setPosterUrl(dto.getPosterUrl());
        return movie;
    }
    public static MovieResponseDTO toResponseDTO(Movie movie){
        return new MovieResponseDTO(
                movie.getId(),
                movie.getTitle(),
                movie.getDescription(),
                movie.getLanguage(),
                movie.getGenre(),
                movie.getDuration(),
                movie.getReleaseDate(),
                movie.getPosterUrl()
        );

    }
}
