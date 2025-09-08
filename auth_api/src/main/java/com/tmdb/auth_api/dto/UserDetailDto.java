package com.tmdb.auth_api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDetailDto {
    private String email;
    private String password;
    private String role;
    private UUID orgId;
}
