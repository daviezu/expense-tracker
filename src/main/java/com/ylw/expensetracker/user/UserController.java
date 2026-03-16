package com.ylw.expensetracker.user;

import com.ylw.expensetracker.common.annotation.CurrentUser;
import com.ylw.expensetracker.common.response.ApiResponse;
import com.ylw.expensetracker.user.dto.UserRequest;
import com.ylw.expensetracker.user.dto.UserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> getMe(
            @CurrentUser Long userId) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        userService.findUserById(userId))
        );
    }

    @PutMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> update(
            @CurrentUser Long userId,
            @Valid @RequestBody UserRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "User updated successfully",
                        userService.updateUser(userId, request))
        );
    }

    @PatchMapping("/me")
    public ResponseEntity<ApiResponse<Void>> delete(
            @CurrentUser Long userId) {
        userService.delete(userId);
        return ResponseEntity.ok(
                ApiResponse.success("User deleted successfully", null)
        );
    }
}