package com.example.demoAibar.Api;


import com.example.demoAibar.Service.LibraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/library")
public class LibraryApi {
    @Autowired
    private LibraryService libraryService;

    @GetMapping("/all")
    public ResponseEntity<?> getAll(){
        return new ResponseEntity<>(libraryService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<?> findById(@PathVariable (name = "id")Long id){
        return new ResponseEntity<>(libraryService.getById(id),HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addLibrary(@RequestBody com.example.demoAibar.Dto.LibraryDto libraryDto){
        libraryService.addLibrary(libraryDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateLibrary(@PathVariable (name = "id")Long id,
                                              @RequestBody com.example.demoAibar.Dto.LibraryDto libraryDto){
        libraryService.updateLibrary(id,libraryDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
