package org.example.bookstorespringboot.service;

import java.util.List;
import org.example.bookstorespringboot.dto.OrderItemByOrderResponseDto;
import org.example.bookstorespringboot.dto.OrderRequestDto;
import org.example.bookstorespringboot.dto.OrderStatusUpdateRequestDto;
import org.example.bookstorespringboot.dto.UserOrdersResponseDto;

public interface OrderService {

    UserOrdersResponseDto createOrder(OrderRequestDto orderRequestDto);

    List<UserOrdersResponseDto> getOrders();

    UserOrdersResponseDto updateOrderStatus(
            Long id,
            OrderStatusUpdateRequestDto updateRequestDto);

    List<OrderItemByOrderResponseDto> getOrderItemsByOrderId(Long id);

    OrderItemByOrderResponseDto getOrderItemByOrderIdAndOrderItemId(
            Long orderId, Long orderItemId);
}
