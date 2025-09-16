package com.vben.admin.controller;

import com.vben.admin.common.response.ApiResponse;
import com.vben.admin.entity.User;
import com.vben.admin.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
@Tag(name = "User", description = "User related endpoints")
public class UserController {

    private final UserService userService;

    @GetMapping("/info")
    @Operation(summary = "Get user information", description = "Get current user information")
    public ApiResponse<User> getUserInfo(@RequestHeader("Authorization") String authorization) {
        try {
            String token = authorization.replace("Bearer ", "");
            User user = userService.getCurrentUser(token);
            // Remove password from response
            user.setPassword(null);
            return ApiResponse.success(user);
        } catch (Exception e) {
            return ApiResponse.error("Unauthorized Exception");
        }
    }
}
