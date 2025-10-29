package com.example.addressbook.controller;

import com.example.addressbook.dto.ApiResponse;
import com.example.addressbook.dto.UserDtos;
import com.example.addressbook.service.TokenService;
import com.example.addressbook.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.HashMap; // <-- 修复：引入 HashMap
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private TokenService tokenService;

    @PostMapping("/register")
    public ApiResponse<Void> registerUser(@Valid @RequestBody UserDtos.UserRegistrationDto userDto) {
        userService.registerUser(userDto);
        return ApiResponse.success("用户注册成功", null);
    }

    @PostMapping("/login")
    public ApiResponse<Map<String, String>> loginUser(@Valid @RequestBody UserDtos.UserLoginDto userDto) {
        Long userId = userService.validateUser(userDto.getUsername(), userDto.getPassword());
        String token = tokenService.generateToken(userId);

        // 修复：Map.of() 是 Java 9+ 的特性，我们项目用的是 Java 1.8
        // 必须使用 Java 1.8 兼容的方式来创建 Map
        Map<String, String> tokenMap = new HashMap<>();
        tokenMap.put("token", token);

        return ApiResponse.success("登录成功", tokenMap);
    }
}