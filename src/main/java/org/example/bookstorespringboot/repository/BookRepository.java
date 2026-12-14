package org.example.bookstorespringboot.repository;

import java.util.Set;
import org.example.bookstorespringboot.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookRepository extends JpaRepository<Book, Long>,
        JpaSpecificationExecutor<Book> {
    boolean existsByIsbn(String normalizedIsbn);

    @Query("""
        SELECT DISTINCT book
        FROM Book book
        JOIN book.categories category
        WHERE category.id IN :categoryIds
        AND book.isDeleted = false
        AND category.isDeleted = false        
            """)
    Page<Book> findAllByCategoryIds(
            @Param("categoryIds") Set<Long> categoryIds,
            Pageable pageable);
}
