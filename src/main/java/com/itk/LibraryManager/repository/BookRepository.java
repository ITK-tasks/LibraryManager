package com.itk.LibraryManager.repository;

import com.itk.LibraryManager.model.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;
import java.util.Optional;


@Repository
public class BookRepository {

    private final JdbcTemplate jdbcTemplate;

    public BookRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Long save(Book book) {
        String sql = "INSERT INTO book(title, author, publication_year) VALUES (?, ?, ?) RETURNING id";
        return jdbcTemplate.queryForObject(sql,Long.class,book.getTitle(),
                book.getAuthor(), Date.valueOf(book.getPublicationYear()));
    }

    public List<Book> findAll(int limit, int offset) {
        String sql = "SELECT * FROM book LIMIT ? OFFSET ?";
        return jdbcTemplate.query(sql,(rs, rowNum) -> new Book(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getDate("publication_year").toLocalDate()
                ), limit, offset);
    }

    public Optional<Book> findById(Long id) {
        String sql = "SELECT * FROM book WHERE id = ?";
        List<Book> list = jdbcTemplate.query(sql, (rs, rowNum) -> new Book(
                rs.getLong("id"),
                rs.getString("title"),
                rs.getString("author"),
                rs.getDate("publication_year").toLocalDate()
        ), id);
        return list.stream().findFirst();
    }

    public void update(Book book) {
        String sql = "UPDATE book SET title=?, author=?, publication_year=? WHERE id=?";
        jdbcTemplate.update(sql,book.getTitle(), book.getAuthor(), Date.valueOf(book.getPublicationYear()),
                book.getId());
    }

    public void delete(Long id) {
        jdbcTemplate.update("DELETE FROM book WHERE id=?", id);
    }
}
