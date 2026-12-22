package org.example.bookstorespringboot.service;

import org.example.bookstorespringboot.dto.AddBookToCartRequestDto;
import org.example.bookstorespringboot.dto.CartItemDto;
import org.example.bookstorespringboot.dto.UpdateBookQuantityRequestDto;

import java.nio.file.AccessDeniedException;

public interface CartItemService {

    CartItemDto addBookToCart(AddBookToCartRequestDto addBookToCart) throws AccessDeniedException;

    CartItemDto updateBookInCart(Long id,
                                 UpdateBookQuantityRequestDto updateBookQuantity) throws AccessDeniedException;

    void deleteBookInCart(Long id) throws AccessDeniedException;
}
