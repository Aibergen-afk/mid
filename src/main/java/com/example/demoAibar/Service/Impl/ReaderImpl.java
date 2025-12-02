package com.example.demoAibar.Service.Impl;


import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ReaderImpl implements com.example.demoAibar.Service.ReaderService {
    private final com.example.demoAibar.Repository.ReaderRepository readerRepository;
    private final com.example.demoAibar.Mapper.ReaderMapper readerMapper;

    @Override
    public List<com.example.demoAibar.Dto.ReaderDto> getAll(){
        return readerMapper.toDtoList(readerRepository.findAll());
    }

    @Override
    public com.example.demoAibar.Dto.ReaderDto getById(Long id){
        return readerMapper.toDto(readerRepository.findById(id).orElseThrow());
    }

    @Override
    public void addReader(com.example.demoAibar.Dto.ReaderDto readerDto){
        readerRepository.save(readerMapper.toEntity(readerDto));
    }

    @Override
    public void updateReader(Long id, com.example.demoAibar.Dto.ReaderDto readerDto){
        com.example.demoAibar.Model.Reader reader= readerMapper.toEntity(readerDto);
        reader.setName(readerDto.getName());
        reader.setReaderBio(readerDto.getDtoBio());
        reader.setAge(readerDto.getAge());
        reader.setLibrary(readerDto.getLibrary());
        reader.setBooks(readerDto.getBooks());

        readerRepository.save(readerMapper.toEntity(readerDto));
    }

    @Override
    public boolean deleteReader(Long id){
        if(!readerRepository.existsById(id)){
            return false;
        }
        readerRepository.deleteById(id);
        return true;
    }
}
