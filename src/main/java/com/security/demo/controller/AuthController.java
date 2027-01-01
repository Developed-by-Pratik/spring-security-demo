package com.security.demo.controller;

import com.security.demo.dto.LoginRequestDto;
import com.security.demo.dto.LoginResponseDto;
import com.security.demo.dto.RegistrationRequestDto;
import com.security.demo.dto.RegistrationResponseDto;
import com.security.demo.entity.User;
import com.security.demo.service.JwtTokenService;
import com.security.demo.service.RegistrationService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenService jwtService;
    private final RegistrationService registrationService;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtTokenService jwtService,
            RegistrationService registrationService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.registrationService = registrationService;
    }

    @PostMapping("/login")
    public LoginResponseDto login(
            @Valid @RequestBody LoginRequestDto loginRequestDto) {

        log.info("Login request received : {}", loginRequestDto.username());
        Authentication authenticationRequest = UsernamePasswordAuthenticationToken.unauthenticated(
                loginRequestDto.username(),
                loginRequestDto.password()
        );
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(authenticationRequest);
        } catch (AuthenticationException exception) {
            log.warn("User authentication failed for user : {}", loginRequestDto.username());
            throw new UsernameNotFoundException("Invalid username or password");
        }
        log.info("User authentication succeeded for user : {}", loginRequestDto.username());

        String token = jwtService.generateToken(authentication);
        log.debug("JWT issued for authenticated user : {}", loginRequestDto.username());
        return new LoginResponseDto(token);
    }

    @PostMapping("/register")
    public RegistrationResponseDto register(
            @Valid @RequestBody RegistrationRequestDto registrationRequestDto) {

        log.info("Registration request received : {}", registrationRequestDto.username());
        User user = registrationService.registerUser(
                registrationRequestDto.username(),
                registrationRequestDto.password()
        );

        log.info("User registration completed : {}", user.getUsername());
        return new RegistrationResponseDto(user.getUsername() + " registered successfully");
    }

}
