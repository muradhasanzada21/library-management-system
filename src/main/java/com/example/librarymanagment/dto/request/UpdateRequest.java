package com.example.librarymanagment.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateRequest {
    @NotBlank
    @Size(max = 25)
    private String title;
    @NotBlank
    @Size(max = 25)
    private String author;
}
