package com.example.Artwork.repository;

import com.example.Artwork.model.Artist;
import java.util.List;
import java.util.Optional;

public interface ArtistRepository {
    List<Artist> findAll();
    Optional<Artist> findById(int id);
    void save(Artist artist);
    void update(int id, Artist artist);
    void deleteById(int id);
}