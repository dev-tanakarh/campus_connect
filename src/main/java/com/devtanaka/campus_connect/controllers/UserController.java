package com.devtanaka.campus_connect.controllers;

import com.devtanaka.campus_connect.model.dto.RoomDetailsDto;
import com.devtanaka.campus_connect.model.dto.RoomDto;
import com.devtanaka.campus_connect.model.dto.UserDetailsDto;
import com.devtanaka.campus_connect.model.dto.UserDto;
import com.devtanaka.campus_connect.services.InquiryService;
import com.devtanaka.campus_connect.services.RoomService;
import com.devtanaka.campus_connect.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/admin/")
public class UserController {

    private final UserService userService;
    private final RoomService roomService;
    private final InquiryService inquiryService;

//    ###### USER ENDPOINTS #######
//    Register new user
    @PostMapping("/users/register_user")
    public UserDetailsDto registerUser(@RequestBody UserDto userDto) {
        return userService.registerUser(userDto);
    }

//    Get All Users
    @GetMapping("users/get_users")
    public List<UserDetailsDto> getAllUsers() {
        return userService.getAllUsers();
    }


//    Get user by ID
    @GetMapping("/users/{id}")
    public UserDetailsDto getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

//    Update user
    @PutMapping("/users/{id}")
    public UserDetailsDto updateUser(@PathVariable Long id, @RequestBody UserDto userDto) {
        return userService.updatUser(userDto, id);
    }

//    Delete user
    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }



}




