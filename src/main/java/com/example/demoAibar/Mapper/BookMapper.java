package com.example.demoAibar.Mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookMapper {
    @Mapping(target = "dtoCode",source = "code")
    com.example.demoAibar.Dto.BookDto toDto (com.example.demoAibar.Model.Book skill);

    @Mapping(target = "code",source = "dtoCode")
    com.example.demoAibar.Model.Book toEntity (com.example.demoAibar.Dto.BookDto skillDto);

    List<com.example.demoAibar.Dto.BookDto> toDtoList(List<com.example.demoAibar.Model.Book> skillEntityList);
}
