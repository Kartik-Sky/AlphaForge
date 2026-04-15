package com.AlphaCore.backend.service;


import com.AlphaCore.backend.dto.UserRegisterRequest;
import com.AlphaCore.backend.dto.UserResponse;
import com.AlphaCore.backend.entity.User;
import com.AlphaCore.backend.exception.UserNotFoundException;
import com.AlphaCore.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserServiceImplementation implements UserService{

    private final UserRepository repository;

    public UserServiceImplementation(UserRepository repository){
        this.repository = repository;
    }

    private UserResponse mapToResponse(User user){
        return UserResponse.builder().
                id(user.getId()).
                username(user.getUsername()).
                email(user.getEmail()).
                emailVerified(user.getEmailVerified()).
                accountStatus(user.getAccountStatus()).
                createdAt(user.getCreatedAt()).
                    build();

    }

    @Override
    public UserResponse registerUser(UserRegisterRequest request)
    {
        User user = User.builder().
                email(request.getEmail()).
                username(request.getUsername()).
                passwordHash(request.getPassword()).
                build();

        User saved_user = repository.save(user);

        return mapToResponse(saved_user);

    }

    @Override
    public UserResponse getUser(UUID id)
    {
        User user = repository.findById(id).orElseThrow(()->new UserNotFoundException("User Not Found"));

        return mapToResponse(user);
    }

}
