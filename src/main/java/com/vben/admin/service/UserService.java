package com.vben.admin.service;

import com.vben.admin.entity.User;
import com.vben.admin.repository.UserRepository;
import com.vben.admin.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public User getCurrentUser(String token) {
        String username = jwtUtil.extractUsername(token);
        if (username == null) {
            throw new RuntimeException("Invalid token");
        }

        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        return userOpt.get();
    }
}
