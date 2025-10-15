package com.example.demoAibar.Service;

import java.util.List;

public interface BookService {
    List<com.example.demoAibar.Dto.BookDto> getAll();
    com.example.demoAibar.Dto.BookDto getById(Long id);
    void addBook(com.example.demoAibar.Dto.BookDto bookDto);
    void updateBook(Long id, com.example.demoAibar.Dto.BookDto bookDto);
}
