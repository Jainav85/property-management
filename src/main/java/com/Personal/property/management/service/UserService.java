package com.Personal.property.management.service;

import com.Personal.property.management.dto.UserDTO;

import java.util.List;

public interface UserService {
    UserDTO register(UserDTO userDTO);
    UserDTO login(String email,String password);
    List<UserDTO> getAllProperties();
}
