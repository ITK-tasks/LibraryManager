package com.itk.LibraryManager.service;

import com.itk.LibraryManager.dto.BookCreateDto;
import com.itk.LibraryManager.model.Book;
import com.itk.LibraryManager.repository.BookRepository;
import com.itk.LibraryManager.util.BookMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BookService {

    private final BookRepository repo;
    private final BookMapper mapper;

    public BookService(BookRepository repo, BookMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    public Long create(BookCreateDto dto) {
        Book book = mapper.toEntity(dto);
        return repo.save(book);
    }
}
