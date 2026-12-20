package com.example.Artwork.exception;

public class ArtworkNotAvailableException extends RuntimeException {
    public ArtworkNotAvailableException(String title) {
        super("Artwork is not available: " + title);
    }
}