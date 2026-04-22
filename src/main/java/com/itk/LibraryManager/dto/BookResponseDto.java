package com.itk.LibraryManager.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BookResponseDto {
    private Long id;
    private String title;
    private String author;
    private LocalDate publicationYear;
}