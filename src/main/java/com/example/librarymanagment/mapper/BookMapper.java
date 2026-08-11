package com.example.librarymanagment.mapper;

import com.example.librarymanagment.dto.request.AddBookRequest;
import com.example.librarymanagment.dto.request.UpdateRequest;
import com.example.librarymanagment.dto.response.BookResponse;
import com.example.librarymanagment.entity.Book;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookMapper {
    List<BookResponse> toBookResponseList(List<Book> books);
    Book toEntity(AddBookRequest request);
    BookResponse toBookResponse(Book book);
    void updateEntity(UpdateRequest request,@MappingTarget Book book);
}
