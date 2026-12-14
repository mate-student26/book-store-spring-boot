package org.example.bookstorespringboot.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record CreateCategoryRequestDto(
        @NotEmpty
        @Size(min = 4, max = 20)
        String name,

        String description
) {
}
