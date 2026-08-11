package com.example.librarymanagment.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "books")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder(toBuilder = true)
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true,length = 10)
    private String bookNumber;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private String language;

    private String publisher;


    //Category olacaq ki hansı ki sonradan bu ayrı Entity olacaq aralarında əlaqə olacaq
    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private Integer pageCount;

    @Column(nullable = false)
    private Integer publicationYear;

    @Column(nullable = false)
    private Integer quantity;



}
