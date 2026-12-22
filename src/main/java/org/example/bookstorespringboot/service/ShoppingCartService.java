package org.example.bookstorespringboot.service;

import org.example.bookstorespringboot.dto.ShoppingCartDto;

import java.nio.file.AccessDeniedException;

public interface ShoppingCartService {

    ShoppingCartDto getShoppingCart() throws AccessDeniedException;
}
