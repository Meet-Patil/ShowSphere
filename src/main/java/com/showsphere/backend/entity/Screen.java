package com.showsphere.backend.entity;


import jakarta.persistence.*;

    @Entity
    @Table(name = "screens")
    public class Screen {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false)
        private String name;

        private Integer totalSeats;

        @ManyToOne
        @JoinColumn(name = "theatre_id", nullable = false)
        private Theatre theatre;

        public Screen() {
        }

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public Integer getTotalSeats() { return totalSeats; }
        public void setTotalSeats(Integer totalSeats) { this.totalSeats = totalSeats; }

        public Theatre getTheatre() { return theatre; }
        public void setTheatre(Theatre theatre) { this.theatre = theatre; }
    }

