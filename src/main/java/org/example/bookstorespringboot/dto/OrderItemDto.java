package org.example.bookstorespringboot.dto;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import org.example.bookstorespringboot.model.Book;
import org.example.bookstorespringboot.model.Order;

@Getter
@Setter
public class OrderItemDto {
    private Long id;
    private Order order;
    private Book book;
    private int quantity;
    private BigDecimal price;
}
