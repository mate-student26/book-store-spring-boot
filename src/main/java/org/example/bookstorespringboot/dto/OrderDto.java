package org.example.bookstorespringboot.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.example.bookstorespringboot.model.OrderItem;
import org.example.bookstorespringboot.model.Status;
import org.example.bookstorespringboot.model.User;

@Getter
@Setter
public class OrderDto {
    private Long id;
    private User user;
    private Status status;
    private BigDecimal total;
    private LocalDateTime orderDate;
    private Set<OrderItem> orderItems;
}
