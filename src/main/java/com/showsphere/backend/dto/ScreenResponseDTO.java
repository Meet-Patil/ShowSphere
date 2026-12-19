
package com.showsphere.backend.dto;

public class ScreenResponseDTO {

    private Long id;
    private String name;
    private Integer totalSeats;
    private Long theatreId;

    public ScreenResponseDTO() {
    }

    public ScreenResponseDTO(Long id, String name, Integer totalSeats, Long theatreId) {
        this.id = id;
        this.name = name;
        this.totalSeats = totalSeats;
        this.theatreId = theatreId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(Integer totalSeats) {
        this.totalSeats = totalSeats;
    }

    public Long getTheatreId() {
        return theatreId;
    }

    public void setTheatreId(Long theatreId) {
        this.theatreId = theatreId;
    }
}
