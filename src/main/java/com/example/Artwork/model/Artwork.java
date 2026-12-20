package com.example.Artwork.model;

import java.util.Objects;

public class Artwork {
    private Integer id;
    private String title;
    private Integer artistId;
    private double price;
    private String status;

    public Artwork() {}

    public Artwork(Integer id, String title, Integer artistId, double price, String status) {
        this.id = id;
        this.title = title;
        this.artistId = artistId;
        this.price = price;
        this.status = status;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getArtistId() { return artistId; }
    public void setArtistId(Integer artistId) { this.artistId = artistId; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Artwork artwork = (Artwork) o;
        return Objects.equals(id, artwork.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Artwork{id=" + id + ", title='" + title + "', artistId=" + artistId
                + ", price=" + price + ", status='" + status + "'}";
    }
}