package org.example.bookstorespringboot.dto;

public record CartItemDto(
        Long id,
        Long bookId,
        int quantity
) {
}
