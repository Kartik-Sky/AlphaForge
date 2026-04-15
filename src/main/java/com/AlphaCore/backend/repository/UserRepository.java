package com.AlphaCore.backend.repository;

import com.AlphaCore.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID>
{

    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);

}
