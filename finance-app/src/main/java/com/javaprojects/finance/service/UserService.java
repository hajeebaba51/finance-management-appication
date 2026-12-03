package com.javaprojects.finance.service;

import com.javaprojects.finance.dto.UserRequestDto;
import com.javaprojects.finance.dto.UserResponseDto;

import java.util.List;

public interface UserService {
    UserResponseDto createUser(UserRequestDto request);

    UserResponseDto getUserById(Long id);

    List<UserResponseDto> getAllUsers();

    void deleteUser(Long id);

    UserResponseDto updateUser(Long id, UserRequestDto request);

    UserResponseDto patchUser(Long id, UserRequestDto request);
}
