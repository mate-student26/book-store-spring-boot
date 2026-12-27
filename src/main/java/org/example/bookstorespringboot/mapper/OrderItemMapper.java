package org.example.bookstorespringboot.mapper;

import java.util.List;
import java.util.Set;
import org.example.bookstorespringboot.config.MapperConfig;
import org.example.bookstorespringboot.dto.OrderItemByOrderResponseDto;
import org.example.bookstorespringboot.model.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface OrderItemMapper {

    @Mapping(target = "bookId", source = "book.id")
    OrderItemByOrderResponseDto toOrderItemByOrderResponseDto(OrderItem orderItem);

    List<OrderItemByOrderResponseDto> toOrderItemByOrderResponseDtoList(
            Set<OrderItem> orderItems
    );
}
