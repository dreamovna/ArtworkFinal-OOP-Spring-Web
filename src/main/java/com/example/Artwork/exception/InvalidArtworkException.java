package com.example.Artwork.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidArtworkException extends RuntimeException {
    public InvalidArtworkException(String message) {
        super(message);
    }
}