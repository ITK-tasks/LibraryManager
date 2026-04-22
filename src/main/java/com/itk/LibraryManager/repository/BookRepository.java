package com.itk.LibraryManager.repository;

import com.itk.LibraryManager.model.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class BookRepository {

    private final JdbcTemplate jdbcTemplate;

    public BookRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Long save(Book book) {
        String sql = "INSERT INTO book(title, author, publication_year) VALUES (?, ?, ?) RETURNING id";
        return jdbcTemplate.queryForObject(sql,Long.class,book.getTitle(),
                book.getAuthor(), book.getPublicationYear());
    }
}
