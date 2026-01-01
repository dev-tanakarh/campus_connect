package com.devtanaka.campus_connect.controllers;

import com.devtanaka.campus_connect.model.dto.UserDetailsDto;
import com.devtanaka.campus_connect.model.dto.UserDto;
import com.devtanaka.campus_connect.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/admin/")
public class AdminController {
    private final UserService userService;

    @PostMapping("/users/register_user")
    public UserDetailsDto registerUser(@RequestBody UserDto userDto) {
        return userService.registerUser(userDto);
    }

    @GetMapping("users//get_users")
    public List<UserDetailsDto> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/users/{id}")
    public UserDetailsDto getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PutMapping("/users/{id}")
    public UserDetailsDto updateUser(@PathVariable Long id, @RequestBody UserDto userDto) {
        return userService.updatUser(userDto, id);
    }
}




