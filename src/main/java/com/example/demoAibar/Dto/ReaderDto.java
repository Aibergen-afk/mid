package com.example.demoAibar.Dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReaderDto {
    private long id;
    private String name;
    private String dtoBio;
    private int age;

}
