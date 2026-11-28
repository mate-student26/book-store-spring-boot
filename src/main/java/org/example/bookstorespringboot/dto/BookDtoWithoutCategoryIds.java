package org.example.bookstorespringboot.dto;

import java.math.BigDecimal;

public record BookDtoWithoutCategoryIds(
        String title,
        String author,
        BigDecimal price,
        String description
) {
}
