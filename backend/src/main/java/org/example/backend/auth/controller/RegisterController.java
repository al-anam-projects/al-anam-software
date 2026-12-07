package org.example.backend.auth.controller;


import org.example.backend.auth.dto.RegisterUserRequest;
import org.example.backend.auth.entity.Users;
import org.example.backend.auth.service.RegisterUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class RegisterController {

    private final RegisterUserService registerUserService;

    public RegisterController(RegisterUserService registerUserService){

        this.registerUserService=registerUserService;
    }

    @PostMapping("/adduser")
    public ResponseEntity<String> createUser(@RequestBody RegisterUserRequest user){

        registerUserService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body("added succesfully");


    }
}
