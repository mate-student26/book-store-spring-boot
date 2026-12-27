package org.example.bookstorespringboot.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.example.bookstorespringboot.model.Status;

public record UserOrdersResponseDto(
        Long id,
        Long userId,
        List<OrderItemByOrderResponseDto> orderItems,
        LocalDateTime orderDate,
        BigDecimal total,
        Status status
) {
}
