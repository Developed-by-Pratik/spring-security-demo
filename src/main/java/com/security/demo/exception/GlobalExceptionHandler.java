package com.security.demo.exception;

import com.security.demo.dto.ErrorResponseDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UsernameAlreadyExistsException.class)
    public ResponseEntity<ErrorResponseDto> handleUsernameAlreadyExists(UsernameAlreadyExistsException exception) {
        log.warn("Registration rejected because the username is already in use");
        ErrorResponseDto errorResponse = new ErrorResponseDto(
            java.time.LocalDateTime.now(),
            "Username already exists",
            exception.getMessage()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleUsernameNotFound(UsernameNotFoundException exception) {
        log.warn("Authentication failed due to invalid username or password");
        ErrorResponseDto errorResponse = new ErrorResponseDto(
            java.time.LocalDateTime.now(),
            "Invalid username or password",
            exception.getMessage()
        );
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
    }

}
