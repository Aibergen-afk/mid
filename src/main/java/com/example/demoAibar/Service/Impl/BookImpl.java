package com.example.demoAibar.Service.Impl;



import com.example.demoAibar.Dto.BookDto;
import com.example.demoAibar.Mapper.BookMapper;
import com.example.demoAibar.Model.Book;
import com.example.demoAibar.Repository.BookRepository;
import com.example.demoAibar.Service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BookImpl implements BookService {
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    @Override
    public List<BookDto> getAll(){
        return bookMapper.toDtoList(bookRepository.findAll());
    }

    @Override
    public BookDto getById(Long id){
        return bookMapper.toDto(bookRepository.findById(id).orElseThrow());
    }



    @Override
    public void addBook(BookDto bookDto){
        bookRepository.save(bookMapper.toEntity(bookDto));
    }

    @Override
    public void updateBook(Long id,BookDto bookDto){
        Book book=bookRepository.findById(id).orElseThrow();

        book.setName(bookDto.getName());
        book.setCode(bookDto.getDtoCode());
        bookRepository.save(book);
    }
}
