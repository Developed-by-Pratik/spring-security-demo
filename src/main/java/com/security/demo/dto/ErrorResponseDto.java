package com.security.demo.dto;

import java.time.LocalDateTime;

public record ErrorResponseDto(LocalDateTime timestamp, String message, String details) {}
