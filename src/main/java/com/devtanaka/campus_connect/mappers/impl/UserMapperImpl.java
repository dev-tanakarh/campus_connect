package com.devtanaka.campus_connect.mappers.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import com.devtanaka.campus_connect.mappers.UserMapper;
import com.devtanaka.campus_connect.model.dto.UserDetailsDto;
import com.devtanaka.campus_connect.model.dto.UserDto;
import com.devtanaka.campus_connect.model.entities.User;


@Component
@RequiredArgsConstructor
public class UserMapperImpl implements UserMapper{

    //private final PasswordEncoder passwordEncoder;

    @Override
    public User toEntity(UserDto userDto) {
        if(userDto == null) return null;
        var user = new User();
        user.setName(userDto.name());
        user.setEmail(userDto.email());
        user.setPasswordHash(userDto.password());
        user.setPhone(userDto.phone());
        user.setRole(userDto.role());
        return user;
    }

    @Override
    public UserDetailsDto toDetailsDto(User user) {
        if(user == null) return null;
        return new UserDetailsDto(
             user.getId(),
             user.getName(),
             user.getEmail(),
             user.getPhone(),
             user.getRole(),
             user.getCreatedAt());
    }



}
