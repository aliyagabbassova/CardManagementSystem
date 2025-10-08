package com.example.exercise.service;

import com.example.exercise.dto.UserDto;
import com.example.exercise.entity.User;

import java.util.List;

public interface UserServiceInterface {
    void saveUser(UserDto user);

    User findUserByEmail(String email);

    List<UserDto> findAllUsers();

    void saveUser(User user);
}
