package com.devtanaka.campus_connect.mappers;

import com.devtanaka.campus_connect.model.dto.UserDetailsDto;
import com.devtanaka.campus_connect.model.dto.UserDto;
import com.devtanaka.campus_connect.model.entities.User;

public interface UserMapper {
    User toEntity(UserDto userDto);
    UserDetailsDto toDetailsDto(User user);
}
