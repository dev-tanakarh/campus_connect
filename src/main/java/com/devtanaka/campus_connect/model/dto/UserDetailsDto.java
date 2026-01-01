package com.devtanaka.campus_connect.model.dto;

import java.time.Instant;

import com.devtanaka.campus_connect.enums.Role;

public record UserDetailsDto(
    Long id,
    String name,
    String email,
    String phone,
    Role role,
    Instant createdAt 
) {

}
