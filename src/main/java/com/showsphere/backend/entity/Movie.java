package com.showsphere.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

    @Entity
    @Table(name = "movies")
    public class Movie {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false)
        private String title;

        private String description;

        private String language;

        private String genre;

        private Integer duration;

        private LocalDate releaseDate;

        private String posterUrl;

        private LocalDateTime createdAt = LocalDateTime.now();

        public Movie() {
        }

        // Getters and Setters

        public Long getId() {
            return id; }
        public void setId(Long id) {
            this.id = id; }

        public String getTitle() {
            return title; }
        public void setTitle(String title) {
            this.title = title; }

        public String getDescription() {
            return description; }
        public void setDescription(String description) {
            this.description = description; }

        public String getLanguage() {
            return language; }
        public void setLanguage(String language) {
            this.language = language; }

        public String getGenre() {
            return genre; }
        public void setGenre(String genre) {
            this.genre = genre; }

        public Integer getDuration() {
            return duration; }
        public void setDuration(Integer duration) {
            this.duration = duration; }

        public LocalDate getReleaseDate() {
            return releaseDate; }
        public void setReleaseDate(LocalDate releaseDate) {
            this.releaseDate = releaseDate; }

        public String getPosterUrl() {
            return posterUrl; }
        public void setPosterUrl(String posterUrl) {
            this.posterUrl = posterUrl; }

        public LocalDateTime getCreatedAt() {
            return createdAt; }
        public void setCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt; }
    }

