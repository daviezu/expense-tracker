package com.ylw.expensetracker.common.config;

import com.ylw.expensetracker.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserValidator {

    private final UserRepository userRepository;

    // avoiding circular dependencies
    public boolean isUserActive(Long userId) {
        return userRepository
                .findByIdAndIsDeletedFalse(userId)
                .isPresent();
    }
}