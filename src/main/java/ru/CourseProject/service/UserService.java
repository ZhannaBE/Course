package ru.CourseProject.service;


import ru.CourseProject.dto.UserDto;
import ru.CourseProject.entity.User;

import java.util.List;

public interface UserService {
    void saveUserRole(UserDto userDTO);
    void saveUser(UserDto userDto);
    User findUserByEmail(String email);
    List<UserDto> findAllUsers();

    UserDto mapToUserDto(User user);
}