package com.example.Artwork.service;

import com.example.Artwork.exception.ArtworkNotFoundException;
import com.example.Artwork.exception.InvalidArtworkException;
import com.example.Artwork.model.Artwork;
import com.example.Artwork.repository.ArtworkRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtworkService {
    private final ArtworkRepository artworkRepository;

    public ArtworkService(ArtworkRepository artworkRepository) {
        this.artworkRepository = artworkRepository;
    }

    public List<Artwork> getAllArtworks() {
        return artworkRepository.findAll();
    }

    public List<Artwork> getArtworkAvailable(String status) {
        return artworkRepository.findByStatus(status);
    }

    public Artwork getArtworkById(int id) {
        return artworkRepository.findById(id)
                .orElseThrow(() -> new ArtworkNotFoundException(id));
    }

    public void addArtwork(Artwork a) {
        validate(a);
        artworkRepository.save(a);
    }

    public void updateArtwork(int id, Artwork a) {
        getArtworkById(id);
        validate(a);
        artworkRepository.update(id, a);
    }

    public void deleteArtwork(int id) {
        getArtworkById(id);
        artworkRepository.deleteById(id);
    }

    public List<Artwork> getArtworksByArtist(int artistId) {
        return artworkRepository.findAll().stream()
                .filter(a -> artistId == a.getArtistId())
                .toList();
    }

    public List<Artwork> getArtworksByMinPtice(double minPrice) {
        return artworkRepository.findByMinPrice(minPrice);
    }

    private void validate(Artwork a) {
        if (a.getTitle() == null || a.getTitle().isBlank()) {
            throw new InvalidArtworkException("Title must not be empty");
        }
        if (a.getPrice() <= 0) {
            throw new InvalidArtworkException("Price must be greater than 0");
        }
        if (a.getArtistId() == null) {
            throw new InvalidArtworkException("Artist must be selected");
        }
    }
}