package org.example.bookstorespringboot.mapper;

import java.util.List;
import org.example.bookstorespringboot.config.MapperConfig;
import org.example.bookstorespringboot.dto.OrderDto;
import org.example.bookstorespringboot.dto.UserOrdersResponseDto;
import org.example.bookstorespringboot.model.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class,
        uses = OrderItemMapper.class)
public interface OrderMapper {

    OrderDto toDto(Order order);

    @Mapping(target = "userId", source = "user.id")
    UserOrdersResponseDto toUserOrdersResponseDto(Order order);

    List<UserOrdersResponseDto> toUserOrdersResponseDtoList(
            List<Order> orders);
}
