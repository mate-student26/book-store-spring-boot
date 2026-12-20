package org.example.bookstorespringboot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateCategoryRequestDto(
        @NotBlank
        @Size(min = 4, max = 20)
        String name,

        @Size(max = 1000)
        String description
) {
}
