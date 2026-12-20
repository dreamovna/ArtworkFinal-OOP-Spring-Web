package com.example.Artwork.repository;

import com.example.Artwork.model.Artist;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcArtistRepository implements ArtistRepository {
    private final JdbcTemplate jdbcTemplate;
    private final BeanPropertyRowMapper<Artist> mapper = new BeanPropertyRowMapper<>(Artist.class);

    public JdbcArtistRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Artist> findAll() {
        return jdbcTemplate.query("SELECT * FROM artists", mapper);
    }

    @Override
    public Optional<Artist> findById(int id) {
        return jdbcTemplate.query("SELECT * FROM artists WHERE id = ?", mapper, id)
                .stream().findFirst();
    }

    @Override
    public void save(Artist a) {
        jdbcTemplate.update("INSERT INTO artists (name, country) VALUES (?, ?)",
                a.getName(), a.getCountry());
    }

    @Override
    public void update(int id, Artist a) {
        jdbcTemplate.update("UPDATE artists SET name = ?, country = ? WHERE id = ?",
                a.getName(), a.getCountry(), id);
    }

    @Override
    public void deleteById(int id) {
        jdbcTemplate.update("DELETE FROM artists WHERE id = ?", id);
    }
}