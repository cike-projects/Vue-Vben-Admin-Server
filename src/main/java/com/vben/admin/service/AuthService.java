package com.vben.admin.service;

import com.vben.admin.dto.LoginRequest;
import com.vben.admin.dto.UserResponse;
import com.vben.admin.entity.User;
import com.vben.admin.repository.UserRepository;
import com.vben.admin.util.JwtUtil;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    // Mock data for permission codes
    private final Map<String, List<String>> userCodes = Map.of(
        "vben", List.of("AC_100100", "AC_100110", "AC_100120", "AC_100010"),
        "admin", List.of("AC_100010", "AC_100020", "AC_100030"),
        "jack", List.of("AC_1000001", "AC_1000002")
    );

    public UserResponse login(LoginRequest request, HttpServletResponse response) {
        Optional<User> userOpt = userRepository.findByUsernameAndPassword(
            request.getUsername(), request.getPassword());

        if (userOpt.isEmpty()) {
            throw new RuntimeException("Username or password is incorrect.");
        }

        User user = userOpt.get();
        String accessToken = jwtUtil.generateAccessToken(user);
        String refreshToken = jwtUtil.generateRefreshToken(user);

        // Set refresh token as HTTP-only cookie
        Cookie cookie = new Cookie("refreshToken", refreshToken);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(30 * 24 * 60 * 60); // 30 days
        response.addCookie(cookie);

        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setUsername(user.getUsername());
        userResponse.setRealName(user.getRealName());
        userResponse.setRoles(user.getRoles());
        userResponse.setHomePath(user.getHomePath());
        userResponse.setAccessToken(accessToken);

        return userResponse;
    }

    public void logout(HttpServletResponse response) {
        Cookie cookie = new Cookie("refreshToken", "");
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(0);
        response.addCookie(cookie);
    }

    public String refreshToken(HttpServletRequest request, HttpServletResponse response) {
        String refreshToken = getRefreshTokenFromCookie(request);
        if (refreshToken == null) {
            throw new RuntimeException("Refresh token not found");
        }

        var claims = jwtUtil.validateRefreshToken(refreshToken);
        if (claims == null) {
            throw new RuntimeException("Invalid refresh token");
        }

        String username = claims.getSubject();
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        User user = userOpt.get();
        String accessToken = jwtUtil.generateAccessToken(user);

        // Reset refresh token cookie
        Cookie cookie = new Cookie("refreshToken", refreshToken);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(30 * 24 * 60 * 60); // 30 days
        response.addCookie(cookie);

        return accessToken;
    }

    public List<String> getUserCodes(String username) {
        return userCodes.getOrDefault(username, List.of());
    }

    private String getRefreshTokenFromCookie(HttpServletRequest request) {
        if (request.getCookies() != null) {
            return Arrays.stream(request.getCookies())
                    .filter(cookie -> "refreshToken".equals(cookie.getName()))
                    .findFirst()
                    .map(Cookie::getValue)
                    .orElse(null);
        }
        return null;
    }
}
