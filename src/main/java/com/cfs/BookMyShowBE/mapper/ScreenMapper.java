package com.cfs.BookMyShowBE.mapper;

import com.cfs.BookMyShowBE.dto.ScreenRequestDTO;
import com.cfs.BookMyShowBE.dto.ScreenResponseDTO;
import com.cfs.BookMyShowBE.entity.Screen;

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
