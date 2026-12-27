package org.example.bookstorespringboot.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import java.nio.file.AccessDeniedException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.example.bookstorespringboot.dto.OrderItemByOrderResponseDto;
import org.example.bookstorespringboot.dto.OrderRequestDto;
import org.example.bookstorespringboot.dto.OrderStatusUpdateRequestDto;
import org.example.bookstorespringboot.dto.UserOrdersResponseDto;
import org.example.bookstorespringboot.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Order controller", description = "Manage orders")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Create order", description = "Place order by the user")
    @ResponseStatus(HttpStatus.CREATED)
    public UserOrdersResponseDto createOrder(
            @RequestBody @Valid OrderRequestDto orderRequestDto) throws AccessDeniedException {
        return orderService.createOrder(orderRequestDto);
    }

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get orders", description = "Get all user's orders")
    @ResponseStatus(HttpStatus.OK)
    public List<UserOrdersResponseDto> getOrders() throws AccessDeniedException {
        return orderService.getOrders();
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update status", description = "Update order status")
    @ResponseStatus(HttpStatus.OK)
    public UserOrdersResponseDto updateOrderStatus(
            @PathVariable @Positive Long id,
            @RequestBody @Valid OrderStatusUpdateRequestDto updateRequestDto)
            throws AccessDeniedException {
        return orderService.updateOrderStatus(id, updateRequestDto);
    }

    @GetMapping("/{id}/items")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get items by id", description = "Get all items by order ID")
    @ResponseStatus(HttpStatus.OK)
    public List<OrderItemByOrderResponseDto> getOrderItemsByOrderId(
            @PathVariable @Positive Long id)
            throws AccessDeniedException {
        return orderService.getOrderItemsByOrderId(id);
    }

    @GetMapping("/{orderId}/items/{orderItemId}")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get order items", description = "Get order items by order ID"
            + " and item ID")
    @ResponseStatus(HttpStatus.OK)
    public OrderItemByOrderResponseDto getOrderItemByOrderIdAndOrderItemId(
            @PathVariable @Positive Long orderId,
            @PathVariable @Positive Long orderItemId) throws AccessDeniedException {
        return orderService.getOrderItemByOrderIdAndOrderItemId(orderId, orderItemId);
    }
}
