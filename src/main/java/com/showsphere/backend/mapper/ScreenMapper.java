package com.showsphere.backend.mapper;

import com.showsphere.backend.dto.ScreenRequestDTO;
import com.showsphere.backend.dto.ScreenResponseDTO;
import com.showsphere.backend.entity.Screen;

public class ScreenMapper {
    public static Screen toEntity(ScreenRequestDTO dto){
        Screen screen =new Screen();
        screen.setName(dto.getName());
        screen.setTotalSeats(dto.getTotalSeats());
        return screen;
    }
    public static ScreenResponseDTO toResponseDTO(Screen screen){
        return new  ScreenResponseDTO(
                screen.getId(),
                screen.getName(),
                screen.getTotalSeats(),
                screen.getTheatre().getId()
        );
    }
}
