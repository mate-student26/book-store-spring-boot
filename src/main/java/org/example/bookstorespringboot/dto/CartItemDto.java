package org.example.bookstorespringboot.dto;

import jakarta.validation.constraints.Min;

public record CartItemDto(
        Long id,
        Long bookId,
        String bookTitle,

        @Min(1)
        int quantity
) {
}
