package org.example.bookstorespringboot.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.bookstorespringboot.dto.ShoppingCartDto;
import org.example.bookstorespringboot.mapper.ShoppingCartMapper;
import org.example.bookstorespringboot.model.ShoppingCart;
import org.example.bookstorespringboot.repository.ShoppingCartRepository;
import org.example.bookstorespringboot.service.ShoppingCartProvider;
import org.example.bookstorespringboot.service.ShoppingCartService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ShoppingCartServiceImpl implements ShoppingCartService {

    private final ShoppingCartRepository shoppingCartRepository;
    private final ShoppingCartMapper shoppingCartMapper;
    private final ShoppingCartProvider shoppingCartProvider;

    @Override
    @Transactional
    public ShoppingCartDto getShoppingCart() {
        ShoppingCart currentUserShoppingCart = shoppingCartProvider.getCurrentUserShoppingCart();

        return shoppingCartMapper.toDto(currentUserShoppingCart);
    }
}
