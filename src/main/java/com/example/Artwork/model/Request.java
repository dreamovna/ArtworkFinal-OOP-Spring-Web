package com.example.Artwork.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Request {
    private Integer id;
    private Integer userId;
    private Integer artworkId;
    private LocalDateTime createdAt;
    private String status;

    public Request() {}

    public Request(Integer id, Integer userId, Integer artworkId, LocalDateTime createdAt, String status) {
        this.id = id;
        this.userId = userId;
        this.artworkId = artworkId;
        this.createdAt = createdAt;
        this.status = status;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public Integer getArtworkId() { return artworkId; }
    public void setArtworkId(Integer artworkId) { this.artworkId = artworkId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Request request = (Request) o;
        return Objects.equals(id, request.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Request{id=" + id + ", userId=" + userId + ", artworkId=" + artworkId
                + ", createdAt=" + createdAt + ", status='" + status + "'}";
    }
}