package com.showsphere.backend.mapper;

import com.showsphere.backend.dto.MovieRequestDTO;
import com.showsphere.backend.dto.MovieResponseDTO;
import com.showsphere.backend.entity.Movie;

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
