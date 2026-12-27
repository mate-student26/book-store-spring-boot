package org.example.bookstorespringboot.dto;

import org.example.bookstorespringboot.model.Status;

public record OrderStatusUpdateRequestDto(
        Status status
) {
}
