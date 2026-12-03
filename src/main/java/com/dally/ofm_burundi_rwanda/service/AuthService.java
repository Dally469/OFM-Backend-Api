package com.dally.ofm_burundi_rwanda.service;


import com.dally.ofm_burundi_rwanda.custom.JwtBlacklist;
import com.dally.ofm_burundi_rwanda.entity.User;
import com.dally.ofm_burundi_rwanda.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    JwtService jwtService;
    @Autowired
    private JwtBlacklist jwtBlacklist;

    public User saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("User with username '" + user.getUsername() + "' already exists");
        }
        return  userRepository.save(user);
    }

    public String generateToken(String username) {
        Optional<User> user = userRepository.findUserByUsername(username);

        return jwtService.generateToken(username);
    }
    public void validateToken(String token) {
        jwtService.validateOnlyToken(token);
    }

    public void validateUserToken(String user, String token) {
        jwtService.validateTokenWithUsername(token, user);
    }

    public void logout(String token) {
        jwtBlacklist.add(token);
    }


    public boolean changePassword(String userId, String oldPassword, String newPassword) {
        UUID userUUID;

        try {
            userUUID = UUID.fromString(userId);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid UUID format for userId");
        }

        User user = userRepository.findById(userUUID).orElseThrow(() -> new RuntimeException("User not found"));

        if (user != null && passwordEncoder.matches(oldPassword, user.getPassword())) {
            user.setPassword(passwordEncoder.encode(newPassword));
            userRepository.save(user);
            return true;
        }
        return false;
    }

    // Get user by ID
    public User getUserById(UUID userId) {
        Optional<User> user = userRepository.findById(userId);
        return user.orElseThrow(() -> new RuntimeException("User not found"));
    }
    public UUID getOrganizationIdFromToken(String token) {
        return jwtService.extractOrganizationId(token);
    }

}
