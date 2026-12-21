package org.example.bookstorespringboot.repository;

import java.util.Optional;
import org.example.bookstorespringboot.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Integer> {
    Optional<CartItem> findById(Long id);

    Optional<CartItem> findByShoppingCartIdAndBookId(
            Long shoppingCartId,
            Long bookId
    );

    void deleteById(Long id);

    Optional<CartItem> findByIdAndShoppingCartUserEmail(
            Long id,
            String email
    );
}
