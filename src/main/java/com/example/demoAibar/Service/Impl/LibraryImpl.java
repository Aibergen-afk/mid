package com.example.demoAibar.Service.Impl;

import com.example.demoAibar.Dto.LibraryDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class LibraryImpl implements com.example.demoAibar.Service.LibraryService {
    private final com.example.demoAibar.Repository.LibraryRepository libraryRepository;
    private final com.example.demoAibar.Mapper.LibraryMapper libraryMapper;

    @Override
    public List<com.example.demoAibar.Dto.LibraryDto> getAll(){
        return libraryMapper.toDtoList(libraryRepository.findAll());
    }

    @Override
    public com.example.demoAibar.Dto.LibraryDto getById(Long id){
        return libraryMapper.toDto(libraryRepository.findById(id).orElseThrow());
    }



    @Override
    public void addLibrary(com.example.demoAibar.Dto.LibraryDto libraryDto){
        libraryRepository.save(libraryMapper.toEntity(libraryDto));
    }

    @Override
    public void updateLibrary(Long id, com.example.demoAibar.Dto.LibraryDto libraryDto){
        com.example.demoAibar.Model.Library library = libraryRepository.findById(id).orElseThrow();

        library.setName(libraryDto.getDtoName());
        libraryRepository.save(library);
    }
}
