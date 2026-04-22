package com.itk.LibraryManager.service;

import com.itk.LibraryManager.dto.BookCreateDto;
import com.itk.LibraryManager.dto.BookResponseDto;
import com.itk.LibraryManager.exception.NotFoundException;
import com.itk.LibraryManager.model.Book;
import com.itk.LibraryManager.repository.BookRepository;
import com.itk.LibraryManager.util.BookMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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
        return repo.save(mapper.toEntity(dto));
    }

    @Transactional(readOnly = true)
    public List<BookResponseDto> getAll(int page, int size) {
        int offset = page * size;
        List<Book> books = repo.findAll(size, offset);
        return books.stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public BookResponseDto getById(Long id) {
        return repo.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new NotFoundException("Книга не найдена: " + id));
    }


    public void update(Long id, BookCreateDto dto) {
        if (repo.findById(id).isEmpty()) {
            throw new NotFoundException("Книга не найдена: " + id);
        }
        repo.update(mapper.toEntity(dto, id));
    }

    public void delete(Long id) {
        if (repo.findById(id).isEmpty()) {
            throw new NotFoundException("Книга не найдена: " + id);
        }
        repo.delete(id);
    }
}
