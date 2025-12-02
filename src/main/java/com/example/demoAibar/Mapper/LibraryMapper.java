package com.example.demoAibar.Mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LibraryMapper {
    @Mapping(target = "dtoName",source = "name")
    com.example.demoAibar.Dto.LibraryDto toDto (com.example.demoAibar.Model.Library library);

    @Mapping(target = "name",source = "dtoName")
    com.example.demoAibar.Model.Library toEntity (com.example.demoAibar.Dto.LibraryDto departmentDto);

    List<com.example.demoAibar.Dto.LibraryDto> toDtoList(List<com.example.demoAibar.Model.Library> libraryEntityList);


}
