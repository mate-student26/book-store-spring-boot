package org.example.bookstorespringboot.service;

import org.example.bookstorespringboot.dto.AddBookToCartRequestDto;
import org.example.bookstorespringboot.dto.CartItemDto;
import org.example.bookstorespringboot.dto.UpdateBookQuantityRequestDto;

public interface CartItemService {

    CartItemDto addBookToCart(AddBookToCartRequestDto addBookToCart);

    CartItemDto updateBookInCart(Long id,
                                 UpdateBookQuantityRequestDto updateBookQuantity);

    void deleteBookInCart(Long id);
}
