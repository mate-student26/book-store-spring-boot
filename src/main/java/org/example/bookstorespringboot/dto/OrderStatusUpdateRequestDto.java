package org.example.bookstorespringboot.dto;

import jakarta.validation.constraints.NotNull;
import org.example.bookstorespringboot.model.Status;

public record OrderStatusUpdateRequestDto(
        @NotNull
        Status status
) {
}
