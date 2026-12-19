package com.showsphere.backend.mapper;

import com.showsphere.backend.dto.TheatreRequestDTO;
import com.showsphere.backend.dto.TheatreResponseDTO;
import com.showsphere.backend.entity.Theatre;

public class TheatreMapper {

    public static Theatre toEntity(TheatreRequestDTO dto){
        Theatre theatre=new Theatre();
        theatre.setAddress(dto.getAddress());
        theatre.setCity(dto.getCity());
        theatre.setName(dto.getName());
        theatre.setPincode(dto.getPincode());
        theatre.setState(dto.getState());
        return theatre;
    }

    public static TheatreResponseDTO toResponseDTO(Theatre theatre){
        return new TheatreResponseDTO(
                theatre.getId(),
                theatre.getName(),
                theatre.getAddress(),
                theatre.getCity(),
                theatre.getState(),
                theatre.getPincode()
        );

    }
}
