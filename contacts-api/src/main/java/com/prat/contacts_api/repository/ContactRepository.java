package com.prat.contacts_api.repository;

import com.prat.contacts_api.models.Contact;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ContactRepository {
    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Contact> contactRowMapper = (rs, rowNum) -> new Contact(
            rs.getLong("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("phone")
    );
    public ContactRepository(JdbcTemplate jdbcTemplate)
    {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Contact> findAll()
    {
        return jdbcTemplate.query(
                "SELECT id, name, email, phone FROM contacts ORDER BY id",
                contactRowMapper);
    }

    public Optional<Contact> findById(Long id) {
        return jdbcTemplate.query(
                        "SELECT id, name, email, phone FROM contacts WHERE id = ?",
                        contactRowMapper,
                        id)
                .stream()
                .findFirst();
    }

    public Contact save(Contact contact) {
        return jdbcTemplate.queryForObject(
                "INSERT INTO contacts (name, email, phone) VALUES (?, ?, ?) " +
                        "RETURNING id, name, email, phone",
                contactRowMapper,
                contact.getName(),
                contact.getEmail(),
                contact.getPhone());
    }

    public boolean update(Long id, Contact contact) {
        int rows = jdbcTemplate.update(
                "UPDATE contacts SET name = ?, email = ?, phone = ? WHERE id = ?",
                contact.getName(),
                contact.getEmail(),
                contact.getPhone(),
                id);
        return rows > 0;
    }

    public boolean deleteById(Long id) {
        int rows = jdbcTemplate.update("DELETE FROM contacts WHERE id = ?", id);
        return rows > 0;
    }



}
