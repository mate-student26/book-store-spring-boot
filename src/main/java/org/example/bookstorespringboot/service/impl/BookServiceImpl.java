package org.example.bookstorespringboot.service.impl;

import java.util.HashSet;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.example.bookstorespringboot.dto.BookDto;
import org.example.bookstorespringboot.dto.BookDtoWithoutCategoryIds;
import org.example.bookstorespringboot.dto.BookSearchParametersDto;
import org.example.bookstorespringboot.dto.CreateBookRequestDto;
import org.example.bookstorespringboot.dto.UpdateBookRequestDto;
import org.example.bookstorespringboot.exception.EntityNotFoundException;
import org.example.bookstorespringboot.exception.IsbnAlreadyExistsException;
import org.example.bookstorespringboot.exception.NoParamsChosenException;
import org.example.bookstorespringboot.mapper.BookMapper;
import org.example.bookstorespringboot.model.Book;
import org.example.bookstorespringboot.model.Category;
import org.example.bookstorespringboot.model.SearchOperator;
import org.example.bookstorespringboot.repository.BookRepository;
import org.example.bookstorespringboot.repository.BookSpecificationBuilder;
import org.example.bookstorespringboot.repository.CategoryRepository;
import org.example.bookstorespringboot.service.BookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;
    private final BookSpecificationBuilder bookSpecificationBuilder;
    private final CategoryRepository categoryRepository;

    @Override
    @Transactional
    public BookDto save(CreateBookRequestDto createBookRequestDto) {

        Book book = bookMapper.toModel(createBookRequestDto);

        book.setCategories(getCategoriesByIds(createBookRequestDto.getCategoryIds()));

        String normalizedIsbn = normalizeIsbn(book.getIsbn());

        if (bookRepository.existsByIsbn(normalizedIsbn)) {
            throw new IsbnAlreadyExistsException(
                    "ISBN: " + normalizedIsbn + " already exists!");
        }

        book.setIsbn(normalizedIsbn);

        Book saved = bookRepository.save(book);
        return bookMapper.toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookDto> findAll(Pageable pageable) {
        return bookRepository.findAll(pageable)
                .map(bookMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public BookDto findById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Can't find book by id " + id));
        return bookMapper.toDto(book);
    }

    @Override
    @Transactional
    public BookDto update(Long id, UpdateBookRequestDto updateBookRequestDto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Can't find book by id " + id));

        bookMapper.updateBookDto(updateBookRequestDto, book);
        book.setIsbn(normalizeIsbn(book.getIsbn()));

        if (updateBookRequestDto.categoryIds() != null) {
            book.setCategories(
                    getCategoriesByIds(updateBookRequestDto.categoryIds()));
        }

        Book updatedBook = bookRepository.save(book);

        return bookMapper.toDto(updatedBook);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Can't find book by id " + id));

        bookRepository.delete(book);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookDto> searchBooks(BookSearchParametersDto params,
                                     SearchOperator operator,
                                     Pageable pageable) {

        if (params.titles() == null
                && params.authors() == null
                && params.minPrice() == null
                && params.maxPrice() == null) {
            throw new NoParamsChosenException(
                    "You must provide at least one search parameter");
        }

        Specification<Book> bookSpecification = bookSpecificationBuilder.build(params, operator);

        return bookRepository.findAll(bookSpecification, pageable)
                .map(bookMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookDtoWithoutCategoryIds> getBooksByCategoryId(Long id, Pageable pageable) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Category with ID " + id + " not found"
                ));

        return bookRepository.findAllByCategories_Id(category.getId(), pageable)
                .map(bookMapper::toDtoWithoutCategories);
    }

    private String normalizeIsbn(String isbn) {
        return isbn.replaceAll("[\\s-]", "");
    }

    private Set<Category> getCategoriesByIds(Set<Long> categoryIds) {
        Set<Category> categories = new HashSet<>();

        for (Long categoryId : categoryIds) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Category with ID " + categoryId + " not found"));

            categories.add(category);
        }

        return categories;
    }
}
