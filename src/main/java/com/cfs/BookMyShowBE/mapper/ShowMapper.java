package com.cfs.BookMyShowBE.mapper;

import com.cfs.BookMyShowBE.dto.ShowRequestDTO;
import com.cfs.BookMyShowBE.dto.ShowResponseDTO;
import com.cfs.BookMyShowBE.entity.Show;

public class ShowMapper {

    public static Show toEntity(ShowRequestDTO dto){
        Show show= new Show();

        show.setStartTime(dto.getStartTime());
        show.setEndTime(dto.getEndTime());
        show.setTicketPrice(dto.getTicketPrice());
        return show ;
    }
    public static ShowResponseDTO toResponseDTO(Show show){
        return  new ShowResponseDTO(
                show.getId(),
                show.getMovie().getId(),
                show.getScreen().getId(),
                show.getStartTime(),
                show.getEndTime(),
                show.getTicketPrice()
        );
    }
}
