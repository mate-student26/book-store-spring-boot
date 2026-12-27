package org.example.bookstorespringboot.service;

import java.nio.file.AccessDeniedException;
import lombok.RequiredArgsConstructor;
import org.example.bookstorespringboot.exception.EntityNotFoundException;
import org.example.bookstorespringboot.model.ShoppingCart;
import org.example.bookstorespringboot.model.User;
import org.example.bookstorespringboot.repository.ShoppingCartRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ShoppingCartProvider {

    private final ShoppingCartRepository shoppingCartRepository;
    private final UserService userService;

    public ShoppingCart getCurrentUserShoppingCart() throws AccessDeniedException {
        User user = userService.getCurrentUser();

        return shoppingCartRepository.findByUserId(user.getId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "ShoppingCart not found"));
    }

    public ShoppingCart getOrCreateShoppingCart() throws AccessDeniedException {
        User user = userService.getCurrentUser();

        ShoppingCart shoppingCart = shoppingCartRepository.findByUserId(user.getId())
                .orElseGet(() -> {
                    ShoppingCart newShoppingCart = new ShoppingCart();
                    newShoppingCart.setUser(user);
                    return shoppingCartRepository.save(newShoppingCart);
                });

        return shoppingCart;
    }
}
