package com.security.demo.service;

import com.security.demo.entity.User;
import com.security.demo.exception.UsernameAlreadyExistsException;
import com.security.demo.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class RegistrationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(String username, String password) {

        log.debug("Checking whether the requested username is available");
        if (userRepository.findByUsername(username).isPresent()) {
            log.warn("Registration rejected because the requested username is already in use");
            throw new UsernameAlreadyExistsException("Username already exists");
        }

        log.debug("Encoding password and creating user record");
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));

        user = userRepository.save(user);
        log.info("User record created successfully");
        return user;
    }

}
