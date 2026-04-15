package com.AlphaCore.backend.service;

import com.AlphaCore.backend.dto.UserRegisterRequest;
import com.AlphaCore.backend.dto.UserResponse;

import java.util.UUID;

public interface UserService {
    UserResponse registerUser(UserRegisterRequest request);
    UserResponse getUser(UUID userId);

}
