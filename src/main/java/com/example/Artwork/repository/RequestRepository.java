package com.example.Artwork.repository;

import com.example.Artwork.model.Request;
import java.util.List;
import java.util.Optional;

public interface RequestRepository {
    void save(Request request);
    List<Request> findByUserId(int userId);
    List<Request> findAll();
    Optional<Request> findById(int id);
    void updateStatus(int id, String status);
}