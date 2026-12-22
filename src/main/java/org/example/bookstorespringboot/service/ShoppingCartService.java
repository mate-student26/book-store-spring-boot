package org.example.bookstorespringboot.service;

import java.nio.file.AccessDeniedException;
import org.example.bookstorespringboot.dto.ShoppingCartDto;

public interface ShoppingCartService {

    ShoppingCartDto getShoppingCart() throws AccessDeniedException;
}
