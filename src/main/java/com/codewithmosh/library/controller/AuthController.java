package com.codewithmosh.library.controller;
import com.codewithmosh.library.DTO.JwtAutothenticationDto;
import com.codewithmosh.library.DTO.RefreshTokenDto;
import com.codewithmosh.library.DTO.UserCredetialsDto;
import com.codewithmosh.library.DTO.UserDto;
import com.codewithmosh.library.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.liquibase.LiquibaseProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.naming.AuthenticationException;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    @PostMapping("/signIn")
    public ResponseEntity<JwtAutothenticationDto> signIn(@RequestBody UserCredetialsDto userCredentialsDto) {

        try {
            JwtAutothenticationDto jwtAutothenticationDto = userService.singIn(userCredentialsDto);
            return ResponseEntity.ok(jwtAutothenticationDto);
        } catch (AuthenticationException e) {
            throw new RuntimeException("Authentication faild" + e.getMessage());
        }
    }

    @PostMapping("/refreshToken")
    public JwtAutothenticationDto refreshToken(@RequestBody RefreshTokenDto refreshTokenDto) throws Exception {
        return userService.refreshToken(refreshTokenDto);
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserDto userDto) {
        try {
            userService.addUser(userDto); // используем твой сервис
            return ResponseEntity.ok("Пользователь успешно зарегистрирован");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ошибка регистрации: " + e.getMessage());
        }
    }




}
