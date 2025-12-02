package com.example.demoAibar.Api;


import com.example.demoAibar.Service.BookService;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/book")
public class BookApi {

    @Autowired
    private BookService bookService;

    @GetMapping("/all")
    public ResponseEntity<?> getAll(){
        return new ResponseEntity<>(bookService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<?> findById(@PathVariable(name = "id")Long id){
        return new ResponseEntity<>(bookService.getById(id),HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addBook(@RequestBody com.example.demoAibar.Dto.BookDto bookDto){
        bookService.addBook(bookDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateBook(@PathVariable(name = "id")Long id,
                                         @RequestBody com.example.demoAibar.Dto.BookDto bookDto){
        bookService.updateBook(id,bookDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
