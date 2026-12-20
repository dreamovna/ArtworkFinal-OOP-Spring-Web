package com.example.Artwork.controller;

import com.example.Artwork.model.Artwork;
import com.example.Artwork.service.ArtworkService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artworks")
public class ArtworkController {
    private final ArtworkService artworkService;

    public ArtworkController(ArtworkService artworkService) {
        this.artworkService = artworkService;
    }

    @GetMapping
    public List<Artwork> getAll() {
        return artworkService.getAllArtworks();
    }

    @GetMapping("/{id}")
    public Artwork getById(@PathVariable int id) {
        return artworkService.getArtworkById(id);
    }


    @GetMapping("/status")
    public List<Artwork> getAvai(@RequestParam String status){
        return artworkService.getArtworkAvailable(status);
    }

    @PostMapping
    public void addArtwork(@RequestBody Artwork artwork) {
        artworkService.addArtwork(artwork);
    }

    @PutMapping("/{id}")
    public void updateArtwork(@PathVariable int id, @RequestBody Artwork artwork) {
        artworkService.updateArtwork(id, artwork);
    }

    @DeleteMapping("/{id}")
    public void deleteArtwork(@PathVariable int id) {
        artworkService.deleteArtwork(id);
    }

    @GetMapping("/search")
    public List<Artwork> getByMinPrice(@RequestParam double minPrice){
        return artworkService.getArtworksByMinPtice(minPrice);
    }



}