package com.itk.LibraryManager.util;

import com.itk.LibraryManager.dto.BookCreateDto;
import com.itk.LibraryManager.dto.BookResponseDto;
import com.itk.LibraryManager.model.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public Book toEntity(BookCreateDto dto) {
        return new Book(null, dto.getTitle(), dto.getAuthor(), dto.getPublicationYear());
    }

    public Book toEntity(BookCreateDto dto, Long id) {
        return new Book(id, dto.getTitle(), dto.getAuthor(), dto.getPublicationYear());
    }

    public BookResponseDto toDto(Book book) {
        BookResponseDto dto = new BookResponseDto();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setPublicationYear(book.getPublicationYear());
        return dto;
    }
}
