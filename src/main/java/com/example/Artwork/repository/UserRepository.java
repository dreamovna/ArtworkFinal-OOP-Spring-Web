package com.example.Artwork.repository;

import com.example.Artwork.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    Optional<User> findByUsername(String username);
    Optional<User> findById(int id);
    List<User> findAll();
}