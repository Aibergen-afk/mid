package com.example.demoAibar.Service;

import java.util.List;

public interface LibraryService {
    List<com.example.demoAibar.Dto.LibraryDto>getAll();
    com.example.demoAibar.Dto.LibraryDto getById(Long id);
    void addLibrary(com.example.demoAibar.Dto.LibraryDto libraryDto);
    void updateLibrary(Long id, com.example.demoAibar.Dto.LibraryDto libraryDto);
}
