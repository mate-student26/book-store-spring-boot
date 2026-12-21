package org.example.bookstorespringboot.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.bookstorespringboot.dto.AddBookToCartRequestDto;
import org.example.bookstorespringboot.dto.CartItemDto;
import org.example.bookstorespringboot.dto.UpdateBookQuantityRequestDto;
import org.example.bookstorespringboot.exception.EntityNotFoundException;
import org.example.bookstorespringboot.mapper.CartItemMapper;
import org.example.bookstorespringboot.model.Book;
import org.example.bookstorespringboot.model.CartItem;
import org.example.bookstorespringboot.model.ShoppingCart;
import org.example.bookstorespringboot.repository.BookRepository;
import org.example.bookstorespringboot.repository.CartItemRepository;
import org.example.bookstorespringboot.service.CartItemService;
import org.example.bookstorespringboot.service.ShoppingCartProvider;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CartItemServiceImpl implements CartItemService {

    private final CartItemRepository cartItemRepository;
    private final BookRepository bookRepository;
    private final CartItemMapper cartItemMapper;
    private final ShoppingCartProvider shoppingCartProvider;

    @Override
    @Transactional
    public CartItemDto addBookToCart(AddBookToCartRequestDto addBookToCart) {
        Book book = bookRepository.findById(addBookToCart.bookId())
                        .orElseThrow(() -> new EntityNotFoundException(
                                "Book with ID " + addBookToCart.bookId() + " not found"));

        ShoppingCart currentUserShoppingCart = shoppingCartProvider
                .getOrCreateShoppingCart();

        CartItem cartItem = cartItemRepository
                .findByShoppingCartIdAndBookId(currentUserShoppingCart.getId(), book.getId())
                        .orElseGet(() -> {
                            CartItem newCartItem = cartItemMapper.toEntity(addBookToCart);
                            newCartItem.setBook(book);
                            newCartItem.setShoppingCart(currentUserShoppingCart);
                            return newCartItem;
                        });

        if (cartItem.getId() != null) {
            cartItem.setQuantity(cartItem.getQuantity() + addBookToCart.quantity());
        }

        CartItem savedCartItem = cartItemRepository.save(cartItem);

        return cartItemMapper.toDto(savedCartItem);
    }

    @Override
    @Transactional
    public CartItemDto updateBookInCart(Long id, UpdateBookQuantityRequestDto updateBookQuantity) {

        CartItem cartItem = userAndCartValidation(id);
        cartItem.setQuantity(updateBookQuantity.quantity());
        cartItemRepository.save(cartItem);

        return cartItemMapper.toDto(cartItem);
    }

    @Override
    @Transactional
    public void deleteBookInCart(Long id) {

        CartItem cartItem = userAndCartValidation(id);

        cartItemRepository.delete(cartItem);
    }

    private CartItem userAndCartValidation(Long id) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        CartItem cartItem = cartItemRepository
                .findByIdAndShoppingCartUserEmail(id, email)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cart item with ID " + id + " not found"
                ));

        return cartItem;
    }
}
