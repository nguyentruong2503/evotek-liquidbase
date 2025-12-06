package com.example.liquidbase.service.impl;

import com.example.liquidbase.converter.UserConverter;
import com.example.liquidbase.dto.UserDTO;
import com.example.liquidbase.entity.UserEntity;
import com.example.liquidbase.repository.impl.UserRepository;
import com.example.liquidbase.service.UserService;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserConverter userConverter;

    @Override
    public List<UserDTO> getAll() {
        List<UserEntity> userEntityList = userRepository.findAll();
        List<UserDTO> userDTOList = new ArrayList<>();
        for(UserEntity userEntity : userEntityList){
            UserDTO userDTO = userConverter.toUserDTO(userEntity);
            userDTOList.add(userDTO);
        }

        return userDTOList;
    }
}
