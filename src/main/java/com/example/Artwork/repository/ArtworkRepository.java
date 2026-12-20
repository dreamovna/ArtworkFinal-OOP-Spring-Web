package com.example.Artwork.repository;

import com.example.Artwork.model.Artwork;
import java.util.List;
import java.util.Optional;

public interface ArtworkRepository {
    List<Artwork> findAll();
    List<Artwork> findByStatus(String status);
    List<Artwork> findByMinPrice(double minPrice);
    Optional<Artwork> findById(int id);
    void save(Artwork artwork);
    void update(int id, Artwork artwork);
    void deleteById(int id);
}