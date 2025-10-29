package com.example.addressbook.service;

import com.example.addressbook.dto.UserDtos;
import com.example.addressbook.exception.AuthException;
import com.example.addressbook.model.User;
import com.example.addressbook.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; // 这个 Bean 是在 SecurityConfig.java 中创建的

    public void registerUser(UserDtos.UserRegistrationDto userDto) {
        // 检查用户名是否已存在
        if (userRepository.findByUsername(userDto.getUsername()).isPresent()) {
            throw new AuthException(409, "用户名已存在");
        }

        User user = new User();
        user.setUsername(userDto.getUsername());
        // 使用 BCrypt 加密密码
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        userRepository.save(user);
    }

    public Long validateUser(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new AuthException(401, "用户名或密码错误"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new AuthException(401, "用户名或密码错误");
        }

        return user.getId();
    }
}