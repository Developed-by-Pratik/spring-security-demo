package com.security.demo.controller;

import com.security.demo.dto.RegistrationRequestDto;
import com.security.demo.dto.RegistrationResponseDto;
import com.security.demo.entity.User;
import com.security.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/register")
public class RegistrationController {

    private final UserService userService;

    public RegistrationController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<RegistrationResponseDto> registerUser(@Valid @RequestBody RegistrationRequestDto request) {
        try {
            User user = userService.registerUser(request);
            RegistrationResponseDto response = new RegistrationResponseDto(user.getUsername() + " registered successfully");
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new RegistrationResponseDto(e.getMessage()));
        }
    }

}

