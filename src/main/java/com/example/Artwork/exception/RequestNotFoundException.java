package com.example.Artwork.exception;

public class RequestNotFoundException extends RuntimeException {
    public RequestNotFoundException(int id) {
        super("Request not found: id=" + id);
    }
}