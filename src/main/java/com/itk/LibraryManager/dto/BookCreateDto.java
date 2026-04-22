package com.itk.LibraryManager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BookCreateDto {

    @NotBlank(message = "Наименование - обязательно.")
    @Size(max = 255)
    private String title;

    @NotBlank
    @Size(min = 2, max = 255)
    private String author;

    @NotNull
    @PastOrPresent(message = "Год публикации не может быть в будущем")
    private LocalDate publicationYear;
}
