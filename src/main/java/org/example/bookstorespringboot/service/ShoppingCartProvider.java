package org.example.bookstorespringboot.service;

import lombok.RequiredArgsConstructor;
import org.example.bookstorespringboot.exception.EntityNotFoundException;
import org.example.bookstorespringboot.model.ShoppingCart;
import org.example.bookstorespringboot.model.User;
import org.example.bookstorespringboot.repository.ShoppingCartRepository;
import org.example.bookstorespringboot.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ShoppingCartProvider {

    private final ShoppingCartRepository shoppingCartRepository;
    private final UserRepository userRepository;

    public ShoppingCart getCurrentUserShoppingCart() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        return shoppingCartRepository.findByUser(user)
                .orElseThrow(() -> new EntityNotFoundException(
                        "ShoppingCart not found"));
    }

    public ShoppingCart getOrCreateShoppingCart() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        ShoppingCart shoppingCart = shoppingCartRepository.findByUser(user)
                .orElseGet(() -> {
                    ShoppingCart newShoppingCart = new ShoppingCart();
                    newShoppingCart.setUser(user);
                    return shoppingCartRepository.save(newShoppingCart);
                });

        return shoppingCart;
    }
}
