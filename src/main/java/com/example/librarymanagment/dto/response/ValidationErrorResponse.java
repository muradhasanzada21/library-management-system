package com.example.librarymanagment.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;
import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@SuperBuilder
public class ValidationErrorResponse extends ErrorResponse{
    private Map<String, List<String>> errors;
}
