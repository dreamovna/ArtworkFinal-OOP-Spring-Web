package com.example.Artwork.service;

import com.example.Artwork.exception.ArtistNotFoundException;
import com.example.Artwork.exception.InvalidArtworkException;
import com.example.Artwork.model.Artist;
import com.example.Artwork.repository.ArtistRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistService {
    private final ArtistRepository artistRepository;


    public ArtistService(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    public List<Artist> getAllArtists() {
        return artistRepository.findAll();
    }

    public Artist getArtistById(int id) {
        return artistRepository.findById(id)
                .orElseThrow(() -> new ArtistNotFoundException(id));
    }

    public void addArtist(Artist a) {
        validate(a);
        artistRepository.save(a);
    }

    public void updateArtist(int id, Artist a) {
        getArtistById(id);
        validate(a);
        artistRepository.update(id, a);
    }

    public void deleteArtist(int id) {
        getArtistById(id);
        artistRepository.deleteById(id);
    }

    private void validate(Artist a) {
        if (a.getName() == null || a.getName().isBlank()) {
            throw new InvalidArtworkException("Artist name must not be empty");
        }
    }
}