package com.cfs.BookMyShowBE.mapper;

import com.cfs.BookMyShowBE.dto.UserRequestDTO;
import com.cfs.BookMyShowBE.dto.UserResponseDTO;
import com.cfs.BookMyShowBE.entity.User;

public class UserMapper {

    public static User toEntity(UserRequestDTO dto){
        User user=new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setPassword(dto.getPassword());

        return user;
    }

    public static UserResponseDTO toResponseDTO(User user){
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getCreatedAt()
        );
    }
}
