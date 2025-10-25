package com.ppk.uts.service;

import com.ppk.uts.dto.ChangePasswordRequest;
import com.ppk.uts.dto.UserDto;

import java.util.List;

public interface UserService {
    public UserDto createUser(UserDto user);
    public UserDto getUserByEmail(String email);

    void changePassword(String email, ChangePasswordRequest request);
    List<UserDto> getAllUsers();

    void deleteUser(Long id);
}
