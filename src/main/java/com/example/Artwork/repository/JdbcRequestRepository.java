package com.example.Artwork.repository;

import com.example.Artwork.model.Request;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcRequestRepository implements RequestRepository {
    private final JdbcTemplate jdbcTemplate;
    private final BeanPropertyRowMapper<Request> mapper = new BeanPropertyRowMapper<>(Request.class);

    public JdbcRequestRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void save(Request r) {
        jdbcTemplate.update(
                "INSERT INTO requests (user_id, artwork_id, created_at, status) VALUES (?, ?, ?, ?)",
                r.getUserId(), r.getArtworkId(), r.getCreatedAt(), r.getStatus());
    }

    @Override
    public List<Request> findByUserId(int userId) {
        return jdbcTemplate.query(
                "SELECT * FROM requests WHERE user_id = ? ORDER BY created_at DESC", mapper, userId);
    }
    @Override
    public List<Request> findAll() {
        return jdbcTemplate.query("SELECT * FROM requests ORDER BY created_at DESC", mapper);
    }

    @Override
    public Optional<Request> findById(int id) {
        return jdbcTemplate.query("SELECT * FROM requests WHERE id = ?", mapper, id)
                .stream().findFirst();
    }

    @Override
    public void updateStatus(int id, String status) {
        jdbcTemplate.update("UPDATE requests SET status = ? WHERE id = ?", status, id);
    }

}