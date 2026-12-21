package org.example.bookstorespringboot.dto;

import jakarta.validation.constraints.Min;

public record UpdateBookQuantityRequestDto(

        @Min(1)
        int quantity
) {
}
