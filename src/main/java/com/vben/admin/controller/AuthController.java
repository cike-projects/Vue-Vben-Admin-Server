package com.vben.admin.controller;

import com.vben.admin.common.response.ApiResponse;
import com.vben.admin.dto.LoginRequest;
import com.vben.admin.dto.UserResponse;
import com.vben.admin.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Authentication related endpoints")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "User login", description = "Authenticate user with username and password")
    public ApiResponse<UserResponse> login(@Valid @RequestBody LoginRequest request,
                                          HttpServletResponse response) {
        try {
            UserResponse userResponse = authService.login(request, response);
            return ApiResponse.success(userResponse);
        } catch (RuntimeException e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    @PostMapping("/logout")
    @Operation(summary = "User logout", description = "Logout current user")
    public ApiResponse<String> logout(HttpServletResponse response) {
        authService.logout(response);
        return ApiResponse.success("");
    }

    @PostMapping("/refresh")
    @Operation(summary = "Refresh access token", description = "Refresh the access token using refresh token from cookie")
    public String refreshToken(HttpServletRequest request, HttpServletResponse response) {
        try {
            return authService.refreshToken(request, response);
        } catch (RuntimeException e) {
            response.setStatus(403);
            return null;
        }
    }

    @GetMapping("/codes")
    @Operation(summary = "Get user permission codes", description = "Get permission codes for the authenticated user")
    public ApiResponse<List<String>> getCodes(@RequestHeader("Authorization") String authorization) {
        try {
            // Extract username from token (simplified for demo)
            // In real implementation, you would decode the JWT token
            String username = extractUsernameFromToken(authorization);
            List<String> codes = authService.getUserCodes(username);
            return ApiResponse.success(codes);
        } catch (Exception e) {
            return ApiResponse.error("Unauthorized Exception");
        }
    }

    private String extractUsernameFromToken(String authorization) {
        // Simplified token extraction for demo
        // In real implementation, decode JWT and extract username
        if ("Bearer mock_token_vben".equals(authorization)) return "vben";
        if ("Bearer mock_token_admin".equals(authorization)) return "admin";
        if ("Bearer mock_token_jack".equals(authorization)) return "jack";
        throw new RuntimeException("Invalid token");
    }
}
