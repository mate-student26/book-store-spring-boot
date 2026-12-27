package org.example.bookstorespringboot.dto;

import jakarta.validation.constraints.NotBlank;

public record OrderRequestDto(

        @NotBlank
        String shippingAddress
) {
}
