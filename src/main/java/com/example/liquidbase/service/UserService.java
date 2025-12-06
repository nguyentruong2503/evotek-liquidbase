package com.example.liquidbase.service;

import com.example.liquidbase.dto.UserDTO;
import com.example.liquidbase.entity.UserEntity;

import java.util.List;

public interface UserService {
    List<UserDTO> getAll();
}
