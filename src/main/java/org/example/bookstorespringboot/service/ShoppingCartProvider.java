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
        User user = getCurrentUser();

        return shoppingCartRepository.findByUserId(user.getId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "ShoppingCart not found"));
    }

    public ShoppingCart getOrCreateShoppingCart() {
        User user = getCurrentUser();

        ShoppingCart shoppingCart = shoppingCartRepository.findByUserId(user.getId())
                .orElseGet(() -> {
                    ShoppingCart newShoppingCart = new ShoppingCart();
                    newShoppingCart.setUser(user);
                    return shoppingCartRepository.save(newShoppingCart);
                });

        return shoppingCart;
    }

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        return user;
    }
}
