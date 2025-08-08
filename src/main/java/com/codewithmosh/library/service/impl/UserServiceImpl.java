package com.codewithmosh.library.service.impl;
import com.codewithmosh.library.DTO.JwtAutothenticationDto;
import com.codewithmosh.library.DTO.RefreshTokenDto;
import com.codewithmosh.library.DTO.UserCredetialsDto;
import com.codewithmosh.library.DTO.UserDto;
import com.codewithmosh.library.entity.User;
import com.codewithmosh.library.mapper.UserMapper;
import com.codewithmosh.library.repository.UserRepository;
import com.codewithmosh.library.security.jwt.JwtService;
import com.codewithmosh.library.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.naming.AuthenticationException;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final JwtService jwtservice;
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public JwtAutothenticationDto singIn(UserCredetialsDto userCredentialsDto) throws AuthenticationException {
        User user = findByCredentials(userCredentialsDto);
        return jwtservice.generateAuthToken(user.getName());
    }

    @Override
    public JwtAutothenticationDto refreshToken(RefreshTokenDto refreshTokenDto) throws Exception {
            String refreshToken = refreshTokenDto.getRefreshToken();
            if (refreshToken != null&&jwtservice.validateToken(refreshToken)){
                User user = findByName(jwtservice.getUsernameFromToken(refreshToken));
                return jwtservice.refreshToken(user.getName(), refreshToken);
            }
           throw new AuthenticationException("Неверный токен");
    }

    @Override
    @Transactional
    public UserDto getUserById(String id) throws ChangeSetPersister.NotFoundException {
        return userMapper.toDto(userRepository.findById(Long.parseLong(id))
                .orElseThrow(ChangeSetPersister.NotFoundException::new));
    }

    @Override
    @Transactional
    public UserDto getUserByUserName(String name) throws ChangeSetPersister.NotFoundException {
        return userMapper.toDto(userRepository.findByName(name)
                .orElseThrow(ChangeSetPersister.NotFoundException::new));
    }

    @Override
    public String addUser(UserDto userDto) {
        User user = userMapper.toEntity(userDto);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        return "User added";
    }

    private User findByCredentials(UserCredetialsDto userCredentialsDto) throws AuthenticationException {

        Optional< User> optionalUser = userRepository.findByName(userCredentialsDto.getUsername());
        if (optionalUser.isPresent()){
            User user = optionalUser.get();
            if (passwordEncoder.matches(userCredentialsDto.getPassword(), user.getPassword())){
                return user;
            }
        }
        throw new AuthenticationException("Неверный логин или пароль");
    }
    private User findByName(String name)throws Exception {

       return userRepository.findByName(name).orElseThrow(()->new Exception(String.
               format("Пользователь с именем %s не найден", name)));
    }
}
