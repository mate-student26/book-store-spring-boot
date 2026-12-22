package org.example.bookstorespringboot.service;

import java.nio.file.AccessDeniedException;
import org.example.bookstorespringboot.dto.AddBookToCartRequestDto;
import org.example.bookstorespringboot.dto.CartItemDto;
import org.example.bookstorespringboot.dto.UpdateBookQuantityRequestDto;

public interface CartItemService {

    CartItemDto addBookToCart(AddBookToCartRequestDto addBookToCart) throws AccessDeniedException;

    CartItemDto updateBookInCart(Long id,
                                 UpdateBookQuantityRequestDto updateBookQuantity)
            throws AccessDeniedException;

    void deleteBookInCart(Long id) throws AccessDeniedException;
}
