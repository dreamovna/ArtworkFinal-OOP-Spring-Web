package com.example.Artwork.repository;

import com.example.Artwork.model.User;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcUserRepository implements UserRepository {
    private final JdbcTemplate jdbcTemplate;
    private final BeanPropertyRowMapper<User> mapper = new BeanPropertyRowMapper<>(User.class);

    public JdbcUserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return jdbcTemplate.query("SELECT * FROM users WHERE username = ?", mapper, username)
                .stream().findFirst();
    }

    @Override
    public Optional<User> findById(int id) {
        return jdbcTemplate.query("SELECT * FROM users WHERE id = ?", mapper, id)
                .stream().findFirst();
    }

    @Override
    public List<User> findAll() {
        return jdbcTemplate.query("SELECT * FROM users", mapper);
    }
}