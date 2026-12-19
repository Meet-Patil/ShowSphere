
package com.showsphere.backend.dto;

import java.time.LocalDate;

public class MovieResponseDTO {

    private Long id;
    private String title;
    private String description;
    private String language;
    private String genre;
    private Integer duration;
    private LocalDate releaseDate;
    private String posterUrl;

    public MovieResponseDTO() {
    }

    public MovieResponseDTO(Long id, String title, String description,
                            String language, String genre, Integer duration,
                            LocalDate releaseDate, String posterUrl) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.language = language;
        this.genre = genre;
        this.duration = duration;
        this.releaseDate = releaseDate;
        this.posterUrl = posterUrl;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }
}
