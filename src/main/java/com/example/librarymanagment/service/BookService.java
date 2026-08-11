package com.example.librarymanagment.service;

import com.example.librarymanagment.dto.request.AddBookRequest;
import com.example.librarymanagment.dto.request.UpdateRequest;
import com.example.librarymanagment.dto.response.BookResponse;
import com.example.librarymanagment.entity.Book;
import com.example.librarymanagment.mapper.BookMapper;
import com.example.librarymanagment.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public List<BookResponse> getAllBooks(){
        return bookMapper.toBookResponseList(bookRepository.findAll());
    }

    public BookResponse addBook(AddBookRequest request ){
        return bookMapper.toBookResponse(bookRepository.save(bookMapper.toEntity(request)));
    }

    public BookResponse updateBook(UpdateRequest request, Long id){
        Book book = bookRepository.findById(id).orElseThrow(()-> new BookNotFoundException(id));
        bookMapper.updateEntity(request,book);
        return bookMapper.toBookResponse(bookRepository.save(book));
    }

    public void deleteBook(Long id){
        Book book = bookRepository.findById(id).orElseThrow(()->new BookNotFoundException(id));
        bookRepository.deleteById(id);
    }
}
