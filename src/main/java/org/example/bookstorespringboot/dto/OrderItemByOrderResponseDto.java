package org.example.bookstorespringboot.dto;

public record OrderItemByOrderResponseDto(
        Long id,
        Long bookId,
        int quantity
) {
}
