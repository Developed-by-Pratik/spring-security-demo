package com.security.demo.controller;

import com.security.demo.dto.RegistartionRequestDto;
import com.security.demo.dto.RegistrationResponseDto;
import com.security.demo.entity.User;
import com.security.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/register")
public class RegistrationController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<RegistrationResponseDto> registerUser(@RequestBody RegistartionRequestDto request) {
        try {
            User user = userService.registerUser(request);
            RegistrationResponseDto response = new RegistrationResponseDto(user.getUsername() + " registered successfully");
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new RegistrationResponseDto(e.getMessage()));
        }
    }

}

