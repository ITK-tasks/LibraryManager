package com.itk.LibraryManager.controller;

import com.itk.LibraryManager.dto.BookCreateDto;
import com.itk.LibraryManager.dto.BookResponseDto;
import com.itk.LibraryManager.service.BookService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
@AutoConfigureMockMvc
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void create() throws Exception {
        BookCreateDto dto = new BookCreateDto();
        dto.setTitle("Test");
        dto.setAuthor("Author");
        dto.setPublicationYear(LocalDate.now());
        Mockito.when(service.create(Mockito.any())).thenReturn(1L);
        mockMvc.perform(post("/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }

    @Test
    void getAll() throws Exception {
        Mockito.when(service.getAll(0, 5)).thenReturn(List.of());
        mockMvc.perform(get("/books"))
                .andExpect(status().isOk());
    }

    @Test
    void getById() throws Exception {
        Mockito.when(service.getById(1L)).thenReturn(new BookResponseDto());
        mockMvc.perform(get("/books/1"))
                .andExpect(status().isOk());
    }

    @Test
    void update() throws Exception {
        BookCreateDto dto = new BookCreateDto();
        dto.setTitle("Updated");
        dto.setAuthor("Author");
        dto.setPublicationYear(LocalDate.now());
        mockMvc.perform(put("/books/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }

    @Test
    void delete() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.delete("/books/1"))
                .andExpect(status().isNoContent());
    }
}
