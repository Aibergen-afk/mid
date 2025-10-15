package com.example.demoAibar.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "t_library")
public class Library {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
}
