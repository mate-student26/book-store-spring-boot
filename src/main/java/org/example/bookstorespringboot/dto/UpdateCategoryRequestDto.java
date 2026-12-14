package org.example.bookstorespringboot.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateCategoryRequestDto(

        @NotBlank
        String name,

        @NotBlank
        String description
) {
}
