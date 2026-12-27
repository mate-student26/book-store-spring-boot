package org.example.bookstorespringboot.service;

import java.nio.file.AccessDeniedException;
import java.util.List;
import org.example.bookstorespringboot.dto.OrderItemByOrderResponseDto;
import org.example.bookstorespringboot.dto.OrderRequestDto;
import org.example.bookstorespringboot.dto.OrderStatusUpdateRequestDto;
import org.example.bookstorespringboot.dto.UserOrdersResponseDto;

public interface OrderService {

    UserOrdersResponseDto createOrder(OrderRequestDto orderRequestDto) throws AccessDeniedException;

    List<UserOrdersResponseDto> getOrders() throws AccessDeniedException;

    UserOrdersResponseDto updateOrderStatus(
            Long id,
            OrderStatusUpdateRequestDto updateRequestDto) throws AccessDeniedException;

    List<OrderItemByOrderResponseDto> getOrderItemsByOrderId(Long id)
            throws AccessDeniedException;

    OrderItemByOrderResponseDto getOrderItemByOrderIdAndOrderItemId(
            Long orderId, Long orderItemId) throws AccessDeniedException;
}
