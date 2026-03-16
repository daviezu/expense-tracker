package com.ylw.expensetracker.auth.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.Instant;

@Getter
@Builder
public class AuthResponse {

    private Long userId;
    private String name;
    private String email;
    private String token;
    private Instant expiresAt;
}