package com.AlphaCore.backend.controller;

import com.AlphaCore.backend.dto.UserRegisterRequest;
import com.AlphaCore.backend.dto.UserResponse;
import com.AlphaCore.backend.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService)
    {
        this.userService = userService;
    }

    @PostMapping("/register")
    public UserResponse register(@RequestBody UserRegisterRequest request)
    {
        return userService.registerUser(request);
    }

    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable UUID id){
        return userService.getUser(id);

    }
}
