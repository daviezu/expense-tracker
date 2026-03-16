package com.ylw.expensetracker.user.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.Instant;

@Getter
@Builder
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private Instant createdAt;
}