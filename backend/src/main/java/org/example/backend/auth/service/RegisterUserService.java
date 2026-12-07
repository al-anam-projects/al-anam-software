package org.example.backend.auth.service;


import org.example.backend.auth.dto.RegisterUserRequest;
import org.example.backend.auth.entity.Users;
import org.example.backend.auth.repo.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegisterUserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public RegisterUserService(UserRepo userRepo, PasswordEncoder passwordEncoder){
        this.userRepo=userRepo;
        this.passwordEncoder=passwordEncoder;
    }


    public String createUser(RegisterUserRequest userRequest) {

        Users user = new Users();

        user.setUsername(userRequest.getUsername());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());
        user.setRole(userRequest.getRole());

        userRepo.save(user);

        return "user added SUCCESFULY";

    }



}
