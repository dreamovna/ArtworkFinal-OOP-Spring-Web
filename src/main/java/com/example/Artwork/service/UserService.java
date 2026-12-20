package com.example.Artwork.service;

import com.example.Artwork.exception.InvalidCredentialsException;
import com.example.Artwork.model.User;
import com.example.Artwork.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User authenticate(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(InvalidCredentialsException::new);
        if (!user.getPassword().equals(password)) {
            throw new InvalidCredentialsException();
        }
        return user;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}