package com.vben.admin.controller;

import com.vben.admin.common.response.ApiResponse;
import com.vben.admin.service.MenuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
@Tag(name = "Menu", description = "Menu related endpoints")
public class MenuController {

    private final MenuService menuService;

    @GetMapping("/all")
    @Operation(summary = "Get all menus", description = "Get all menus for the authenticated user")
    public ApiResponse<List<Map<String, Object>>> getAllMenus(@RequestHeader("Authorization") String authorization) {
        try {
            // Extract username from token (simplified for demo)
            String username = extractUsernameFromToken(authorization);
            List<Map<String, Object>> menus = menuService.getUserMenus(username);
            return ApiResponse.success(menus);
        } catch (Exception e) {
            return ApiResponse.error("Unauthorized Exception");
        }
    }

    private String extractUsernameFromToken(String authorization) {
        // Simplified token extraction for demo
        if ("Bearer mock_token_vben".equals(authorization)) return "vben";
        if ("Bearer mock_token_admin".equals(authorization)) return "admin";
        if ("Bearer mock_token_jack".equals(authorization)) return "jack";
        throw new RuntimeException("Invalid token");
    }
}
