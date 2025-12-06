package com.example.liquidbase.converter;

import com.example.liquidbase.dto.UserDTO;
import com.example.liquidbase.entity.UserEntity;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserConverter {
    @Autowired
    private ModelMapper modelMapper;

    public UserDTO toUserDTO(UserEntity userEntity){
        UserDTO dto = modelMapper.map(userEntity, UserDTO.class);
        return dto;
    }
}
