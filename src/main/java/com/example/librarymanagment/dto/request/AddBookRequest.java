package com.example.librarymanagment.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddBookRequest {
    @NotBlank
    @Size(min =4 , max = 10)
    private String bookNumber;

    @NotBlank
    @Size(max = 25)
    private String title;

    @NotBlank(message = "must not be blank")
    @Size(max = 25,message = "Field must be {max} character")
    private String author;
    @NotBlank
    @Size(max = 25)
    private String language;
    @NotBlank
    @Size(max = 30)
    private String publisher;

    @NotBlank
    @Size(max = 15)
    private String category;

    @Positive
    @Max(9999)
    private Integer pageCount;

    @Min(1000)
    @Max(2026)
    private Integer publicationYear;

    @PositiveOrZero
    private Integer quantity;
}
