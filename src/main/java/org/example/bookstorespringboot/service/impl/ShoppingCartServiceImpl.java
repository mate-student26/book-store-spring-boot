package org.example.bookstorespringboot.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.bookstorespringboot.dto.ShoppingCartDto;
import org.example.bookstorespringboot.mapper.ShoppingCartMapper;
import org.example.bookstorespringboot.model.ShoppingCart;
import org.example.bookstorespringboot.service.ShoppingCartProvider;
import org.example.bookstorespringboot.service.ShoppingCartService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.file.AccessDeniedException;

@Service
@RequiredArgsConstructor
public class ShoppingCartServiceImpl implements ShoppingCartService {

    private final ShoppingCartMapper shoppingCartMapper;
    private final ShoppingCartProvider shoppingCartProvider;

    @Override
    @Transactional(readOnly = true)
    public ShoppingCartDto getShoppingCart() throws AccessDeniedException {
        ShoppingCart currentUserShoppingCart = shoppingCartProvider
                .getCurrentUserShoppingCart();

        return shoppingCartMapper.toDto(currentUserShoppingCart);
    }
}
