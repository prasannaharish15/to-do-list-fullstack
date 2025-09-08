package com.example.TodoApplication.controller;


import com.example.TodoApplication.model.User;
import com.example.TodoApplication.service.AuthService;
import com.example.TodoApplication.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user){
        if(authService.findEmail(user.getEmail()).isPresent()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email Already Exits");
        }
        return authService.addUser(user);
    }

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User user){
        Optional<User> exitsingUser=authService.findEmail(user.getEmail());
        if(exitsingUser.isEmpty()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid Email or Password");
        }
        User dbUser=exitsingUser.get();
        if(!passwordEncoder.matches(user.getPassword(), dbUser.getPassword())){
             return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid Email or Password");
        }
        String token=jwtUtil.generateToken(dbUser.getEmail());
        return ResponseEntity.status(HttpStatus.OK).body(token);
    }
}
