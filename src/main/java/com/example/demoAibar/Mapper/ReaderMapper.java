package com.example.demoAibar.Mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface ReaderMapper {
    @Mapping(target="dtoBio",source="userBio")
    com.example.demoAibar.Dto.ReaderDto toDto (com.example.demoAibar.Model.Reader user);

    @Mapping(target ="userBio", source="dtoBio")
    com.example.demoAibar.Model.Reader toEntity (com.example.demoAibar.Dto.ReaderDto userDto);

    List<com.example.demoAibar.Dto.ReaderDto> toDtoList(List<com.example.demoAibar.Model.Reader> userEntityList);
}
