package com.devtanaka.campus_connect.services.impl;

import com.devtanaka.campus_connect.mappers.UserMapper;
import com.devtanaka.campus_connect.model.dto.UserDetailsDto;
import com.devtanaka.campus_connect.model.dto.UserDto;
import com.devtanaka.campus_connect.model.entities.User;
import com.devtanaka.campus_connect.repositories.UserRepository;
import com.devtanaka.campus_connect.services.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDetailsDto registerUser(UserDto userDto) {
        User user = userMapper.toEntity(userDto);
        user = userRepository.save(user);
        return userMapper.toDetailsDto(user);
    }

    @Override
    public UserDetailsDto getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return userMapper.toDetailsDto(user);
    }

    @Override
    public List<UserDetailsDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDetailsDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserDetailsDto updatUser(UserDto userDto, Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        user.setName(userDto.name());
        user.setEmail(userDto.email());
        user.setPhone(userDto.phone());
        user.setRole(userDto.role());
        return userMapper.toDetailsDto(user);
    }

    @Override
    public String deleteUser(Long id) {
        userRepository.deleteById(id);
        return "User deleted";
    }
}
