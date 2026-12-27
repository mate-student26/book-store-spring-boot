package org.example.bookstorespringboot.repository;

import java.util.List;
import java.util.Optional;
import org.example.bookstorespringboot.model.Order;
import org.example.bookstorespringboot.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findAllByUser(User user);

    Optional<Order> findById(Long id);

    Optional<Order> findByIdAndUser(Long id, User user);
}
