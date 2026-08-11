package com.example.librarymanagment.controller;

import com.example.librarymanagment.dto.request.AddBookRequest;
import com.example.librarymanagment.dto.request.UpdateRequest;
import com.example.librarymanagment.dto.response.BookResponse;
import com.example.librarymanagment.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @GetMapping
    public ResponseEntity<List<BookResponse>> getAllBooks(){
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @PostMapping
    public ResponseEntity<BookResponse> addBook(@Valid @RequestBody AddBookRequest request){
        return ResponseEntity.status(201).body(bookService.addBook(request));
    }

    @PutMapping("{id}")
    public ResponseEntity<BookResponse> updateBook(@Valid @RequestBody UpdateRequest request, @PathVariable  Long id){
        return ResponseEntity.ok(bookService.updateBook(request,id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}
