package com.codewithmosh.library.service;

import com.codewithmosh.library.DTO.JwtAutothenticationDto;
import com.codewithmosh.library.DTO.RefreshTokenDto;
import com.codewithmosh.library.DTO.UserCredetialsDto;
import com.codewithmosh.library.DTO.UserDto;
import org.springframework.data.crossstore.ChangeSetPersister;

import javax.naming.AuthenticationException;

public interface UserService {
    JwtAutothenticationDto singIn(UserCredetialsDto userCredentialsDto) throws AuthenticationException;
    JwtAutothenticationDto refreshToken(RefreshTokenDto refreshTokenDto) throws Exception;
    UserDto getUserById(String id) throws ChangeSetPersister.NotFoundException;
    UserDto getUserByUserName(String name) throws ChangeSetPersister.NotFoundException;
    String addUser(UserDto user);
}
