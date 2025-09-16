package com.vben.admin.dto;

import lombok.Data;

import java.util.List;

@Data
public class UserResponse {
    private Long id;
    private String username;
    private String realName;
    private List<String> roles;
    private String homePath;
    private String accessToken;
}
