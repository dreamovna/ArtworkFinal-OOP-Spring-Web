package com.example.Artwork.service;

import com.example.Artwork.exception.ArtworkNotAvailableException;
import com.example.Artwork.exception.InvalidRequestException;
import com.example.Artwork.exception.RequestNotFoundException;
import com.example.Artwork.model.Artwork;
import com.example.Artwork.model.Request;
import com.example.Artwork.repository.RequestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RequestService {
    private final RequestRepository requestRepository;
    private final ArtworkService artworkService;

    public RequestService(RequestRepository requestRepository, ArtworkService artworkService) {
        this.requestRepository = requestRepository;
        this.artworkService = artworkService;
    }

    @Transactional
    public void createRequest(int userId, int artworkId) {
        Artwork artwork = artworkService.getArtworkById(artworkId);
        if (!"Available".equals(artwork.getStatus())) {
            throw new ArtworkNotAvailableException(artwork.getTitle());
        }
        requestRepository.save(new Request(null, userId, artworkId, LocalDateTime.now(), "NEW"));
        changeArtworkStatus(artworkId, "Reserved");
    }

    public List<Request> getRequestsByUser(int userId) {
        return requestRepository.findByUserId(userId);
    }

    public List<Request> getAllRequests() {
        return requestRepository.findAll();
    }

    @Transactional
    public void approve(int requestId) {
        Request r = getPendingRequest(requestId);
        requestRepository.updateStatus(requestId, "APPROVED");
        changeArtworkStatus(r.getArtworkId(), "Sold");
    }

    @Transactional
    public void reject(int requestId) {
        Request r = getPendingRequest(requestId);
        requestRepository.updateStatus(requestId, "REJECTED");
        changeArtworkStatus(r.getArtworkId(), "Available");
    }

    private Request getPendingRequest(int id) {
        Request r = requestRepository.findById(id)
                .orElseThrow(() -> new RequestNotFoundException(id));
        if (!"NEW".equals(r.getStatus())) {
            throw new InvalidRequestException("Request is already processed");
        }
        return r;
    }

    private void changeArtworkStatus(int artworkId, String status) {
        Artwork artwork = artworkService.getArtworkById(artworkId);
        artwork.setStatus(status);
        artworkService.updateArtwork(artworkId, artwork);
    }
}