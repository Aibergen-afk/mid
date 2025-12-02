package com.example.demoAibar.Model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@Table(name = "t_reader")
@AllArgsConstructor
@NoArgsConstructor
public class Reader {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private int age;
    @Column(name = "bio")
    private String readerBio;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="library_id")
    private Library library;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "t_book_reader",
            joinColumns=@JoinColumn(name = "reader_id"),
            inverseJoinColumns = @JoinColumn(name = "book_id")
    )
    private Set<Book> books=new HashSet<>();
    public void setLibrary(Library library) {
    }

    public void setBooks(Set<Book> books) {

    }
}
