package com.Personal.property.management.controller;

import com.Personal.property.management.dto.UserDTO;
import com.Personal.property.management.repository.UserRepository;
import com.Personal.property.management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public ResponseEntity<List<UserDTO>> getAllProperties()
    {
        List<UserDTO> listOfDTO = userService.getAllProperties();
        ResponseEntity<List<UserDTO>> responseEntity = new ResponseEntity<>(listOfDTO,HttpStatus.OK);
        return responseEntity;
    }

    @PostMapping("/register")
    public ResponseEntity<UserDTO> register(@RequestBody UserDTO userDTO)
    {
        userDTO=userService.register(userDTO);
        ResponseEntity<UserDTO> responseEntity = new ResponseEntity<>(userDTO, HttpStatus.CREATED);
        return responseEntity;
    }
}
