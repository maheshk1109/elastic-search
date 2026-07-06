package com.contiq.user.controller;

import com.contiq.user.dto.UserDto;
import com.contiq.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Users", description = "User registration and authentication APIs")
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Operation(summary = "Register a new user")
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserDto.Response register(@Valid @RequestBody UserDto.RegisterRequest request) {
        return userService.register(request);
    }

    @Operation(summary = "Login with email and password")
    @PostMapping("/login")
    public UserDto.LoginResponse login(@Valid @RequestBody UserDto.LoginRequest request) {
        return userService.login(request);
    }

    @Operation(summary = "Get user by ID")
    @GetMapping("/{id}")
    public UserDto.Response getUser(@PathVariable Long id) {
        return userService.getUser(id);
    }
}
