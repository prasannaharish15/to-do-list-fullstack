package com.example.TodoApplication.service;

import com.example.TodoApplication.configuration.SecurityConfig;
import com.example.TodoApplication.model.User;
import com.example.TodoApplication.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Optional<User> findEmail(String email){
        return userRepo.findByemail(email);
    }

    public ResponseEntity<?> addUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepo.save(user);
        return ResponseEntity.status(HttpStatus.OK).body("Sucessfully User Added");
    }
}
