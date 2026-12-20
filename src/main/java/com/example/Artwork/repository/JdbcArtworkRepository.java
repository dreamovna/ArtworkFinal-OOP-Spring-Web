package com.example.Artwork.repository;

import com.example.Artwork.model.Artwork;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcArtworkRepository implements ArtworkRepository {
    private final JdbcTemplate jdbcTemplate;
    private final BeanPropertyRowMapper<Artwork> mapper = new BeanPropertyRowMapper<>(Artwork.class);

    public JdbcArtworkRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Artwork> findAll() {
        return jdbcTemplate.query("SELECT * FROM artworks", mapper);
    }

    @Override
    public List<Artwork> findByStatus(String status) {
        return jdbcTemplate.query("SELECT * FROM artworks WHERE status = ?", mapper, status);
    }

    @Override
    public List<Artwork> findByMinPrice(double minPrice) {
        return jdbcTemplate.query("SELECT * FROM artworks WHERE price > ?", mapper, minPrice);
    }

    @Override
    public Optional<Artwork> findById(int id) {
        return jdbcTemplate.query("SELECT * FROM artworks WHERE id = ?", mapper, id)
                .stream().findFirst();
    }

    @Override
    public void save(Artwork a) {
        jdbcTemplate.update(
                "INSERT INTO artworks (title, artist_id, price, status) VALUES (?, ?, ?, ?)",
                a.getTitle(), a.getArtistId(), a.getPrice(), a.getStatus());
    }

    @Override
    public void update(int id, Artwork a) {
        jdbcTemplate.update(
                "UPDATE artworks SET title = ?, artist_id = ?, price = ?, status = ? WHERE id = ?",
                a.getTitle(), a.getArtistId(), a.getPrice(), a.getStatus(), id);
    }

    @Override
    public void deleteById(int id) {
        jdbcTemplate.update("DELETE FROM artworks WHERE id = ?", id);
    }
}