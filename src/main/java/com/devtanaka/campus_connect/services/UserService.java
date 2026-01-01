package com.devtanaka.campus_connect.services;

import java.util.List;

import com.devtanaka.campus_connect.model.dto.UserDetailsDto;
import com.devtanaka.campus_connect.model.dto.UserDto;
import com.devtanaka.campus_connect.model.entities.User;

public interface UserService {
    UserDetailsDto registerUser(UserDto userDto);
    UserDetailsDto getUserById(Long id);
    List<UserDetailsDto> getAllUsers();
    UserDetailsDto updatUser(UserDto userDto, Long id);
    String deleteUser(Long id);
}
