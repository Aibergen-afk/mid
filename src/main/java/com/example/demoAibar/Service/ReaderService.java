package com.example.demoAibar.Service;

import java.util.List;

public interface ReaderService {
    List<com.example.demoAibar.Dto.ReaderDto> getAll();
    com.example.demoAibar.Dto.ReaderDto getById(Long id);
    void addReader(com.example.demoAibar.Dto.ReaderDto readerDto);
    void updateReader(Long id, com.example.demoAibar.Dto.ReaderDto readerDto);
    boolean deleteReader(Long id);
}
