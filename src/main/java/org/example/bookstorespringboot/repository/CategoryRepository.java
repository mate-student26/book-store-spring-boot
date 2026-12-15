package org.example.bookstorespringboot.repository;

import java.util.Optional;
import org.example.bookstorespringboot.model.Book;
import org.example.bookstorespringboot.model.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CategoryRepository extends JpaRepository<Category,Long> {

    boolean existsByName(String name);

    Optional<Category> findByNameIgnoreCase(String name);

    @Query("""
        SELECT b FROM Book b
        JOIN b.categories c
        WHERE c.id = :id
        AND b.isDeleted = false        
            """)
    Page<Book> findAllByCategoryId(
            @Param("id") Long id, Pageable pageable);
}
