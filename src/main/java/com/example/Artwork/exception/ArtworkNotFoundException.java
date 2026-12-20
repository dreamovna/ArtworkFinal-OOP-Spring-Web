package com.example.Artwork.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ArtworkNotFoundException extends RuntimeException {
    public ArtworkNotFoundException(int id) {
        super("Artwork not found: id=" + id);
    }
}