package org.example.bookstorespringboot.repository;

import org.example.bookstorespringboot.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
