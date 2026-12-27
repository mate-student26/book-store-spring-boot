package org.example.bookstorespringboot.service.impl;

import java.math.BigDecimal;
import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.example.bookstorespringboot.dto.OrderItemByOrderResponseDto;
import org.example.bookstorespringboot.dto.OrderRequestDto;
import org.example.bookstorespringboot.dto.OrderStatusUpdateRequestDto;
import org.example.bookstorespringboot.dto.UserOrdersResponseDto;
import org.example.bookstorespringboot.exception.EmptyShoppingCartException;
import org.example.bookstorespringboot.exception.NoOrderItemsFoundException;
import org.example.bookstorespringboot.exception.NoOrdersFoundException;
import org.example.bookstorespringboot.mapper.OrderItemMapper;
import org.example.bookstorespringboot.mapper.OrderMapper;
import org.example.bookstorespringboot.model.CartItem;
import org.example.bookstorespringboot.model.Order;
import org.example.bookstorespringboot.model.OrderItem;
import org.example.bookstorespringboot.model.ShoppingCart;
import org.example.bookstorespringboot.model.Status;
import org.example.bookstorespringboot.model.User;
import org.example.bookstorespringboot.repository.OrderItemRepository;
import org.example.bookstorespringboot.repository.OrderRepository;
import org.example.bookstorespringboot.service.OrderService;
import org.example.bookstorespringboot.service.ShoppingCartProvider;
import org.example.bookstorespringboot.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;
    private final ShoppingCartProvider shoppingCartProvider;
    private final UserService userService;
    private final OrderItemRepository orderItemRepository;

    @Override
    @Transactional
    public UserOrdersResponseDto createOrder(OrderRequestDto orderRequestDto)
            throws AccessDeniedException {
        ShoppingCart shoppingCart = shoppingCartProvider.getOrCreateShoppingCart();

        Set<CartItem> cartItems = shoppingCart.getCartItems();
        if (cartItems.isEmpty()) {
            throw new EmptyShoppingCartException("Shopping cart is empty");
        }

        Order order = new Order();
        order.setUser(shoppingCart.getUser());
        order.setStatus(Status.PENDING);
        order.setShippingAddress(orderRequestDto.shippingAddress());
        order.setOrderDate(LocalDateTime.now());

        Set<OrderItem> orderItems = new HashSet<>();

        for (CartItem cartItem : cartItems) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setBook(cartItem.getBook());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getBook().getPrice());

            orderItems.add(orderItem);
        }

        order.setOrderItems(orderItems);

        BigDecimal totalPrice = BigDecimal.ZERO;
        for (OrderItem orderItem : orderItems) {
            BigDecimal price = orderItem.getPrice()
                    .multiply(BigDecimal.valueOf(orderItem.getQuantity()));

            totalPrice = totalPrice.add(price);
        }

        order.setTotal(totalPrice);

        Order savedOrder = orderRepository.save(order);

        shoppingCart.getCartItems().clear();

        return orderMapper.toUserOrdersResponseDto(savedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserOrdersResponseDto> getOrders() throws AccessDeniedException {
        User user = userService.getCurrentUser();

        List<Order> orders = orderRepository.findAllByUser(user);

        if (orders.isEmpty()) {
            throw new NoOrdersFoundException("No orders found for user: " + user.getEmail());
        }

        return orderMapper.toUserOrdersResponseDtoList(orders);
    }

    @Override
    @Transactional
    public UserOrdersResponseDto updateOrderStatus(
            Long id,
            OrderStatusUpdateRequestDto updateRequestDto) throws AccessDeniedException {

        Order order = orderRepository.findById(id).orElseThrow(
                () -> new NoOrdersFoundException("No orders found for id: " + id)
        );

        order.setStatus(updateRequestDto.status());

        return orderMapper.toUserOrdersResponseDto(order);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderItemByOrderResponseDto> getOrderItemsByOrderId(Long id)
            throws AccessDeniedException {
        User user = userService.getCurrentUser();

        Order order = orderRepository.findByIdAndUser(id, user).orElseThrow(
                () -> new NoOrdersFoundException("No orders found for id: " + id));

        Set<OrderItem> orderItems = order.getOrderItems();

        if (orderItems.isEmpty()) {
            throw new NoOrderItemsFoundException("No order items found for order id: " + id);
        }

        return orderItemMapper.toOrderItemByOrderResponseDtoList(orderItems);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderItemByOrderResponseDto getOrderItemByOrderIdAndOrderItemId(
            Long orderId, Long orderItemId) throws AccessDeniedException {

        User user = userService.getCurrentUser();

        Order order = orderRepository.findByIdAndUser(orderId, user).orElseThrow(
                () -> new NoOrdersFoundException("No orders found for id: " + orderId
                + " and user: " + user.getEmail()));

        OrderItem orderItem = orderItemRepository.findByIdAndOrder(orderItemId, order)
                .orElseThrow(() -> new NoOrderItemsFoundException(
                        "No order items found for order item id: " + orderId
                + " and oder: " + order));

        return orderItemMapper.toOrderItemByOrderResponseDto(orderItem);
    }
}
