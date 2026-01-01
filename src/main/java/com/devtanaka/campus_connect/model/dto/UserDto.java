package com.devtanaka.campus_connect.model.dto;

import com.devtanaka.campus_connect.enums.Role;

public record UserDto(
    String name,
    String email,
    String password,
    String phone,
    Role role
) {

}
