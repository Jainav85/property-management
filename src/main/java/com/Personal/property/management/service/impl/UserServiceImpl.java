package com.Personal.property.management.service.impl;

import com.Personal.property.management.converter.UserConverter;
import com.Personal.property.management.dto.UserDTO;
import com.Personal.property.management.entity.UserEntity;
import com.Personal.property.management.repository.UserRepository;
import com.Personal.property.management.service.UserService;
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
    public UserDTO register(UserDTO userDTO) {
        UserEntity userEntity = new UserEntity();
        userEntity = userConverter.convertDtoToEntity(userDTO);
        userEntity = userRepository.save(userEntity);
        userDTO = userConverter.convertEntityToDTO(userEntity);
        return userDTO;
    }

    @Override
    public UserDTO login(String email, String password) {
        return null;
    }

    @Override
    public List<UserDTO> getAllProperties() {
        List<UserEntity> listOfProps= (List<UserEntity>) userRepository.findAll();
        List<UserDTO> dtos = new ArrayList<>();
        for(UserEntity uE:listOfProps)
        {
            UserDTO dto = new UserDTO();
            dto = userConverter.convertEntityToDTO(uE);
            dtos.add(dto);
        }
        return dtos;
    }
}
