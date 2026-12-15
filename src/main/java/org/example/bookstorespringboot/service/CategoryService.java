package org.example.bookstorespringboot.service;

import org.example.bookstorespringboot.dto.BookDtoWithoutCategoryIds;
import org.example.bookstorespringboot.dto.CategoryDto;
import org.example.bookstorespringboot.dto.CreateCategoryRequestDto;
import org.example.bookstorespringboot.dto.UpdateCategoryRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {

    Page<CategoryDto> findAll(Pageable pageable);

    CategoryDto getById(Long id);

    CategoryDto save(CreateCategoryRequestDto categoryDto);

    CategoryDto update(Long id, UpdateCategoryRequestDto updateCategoryRequestDto);

    void deleteById(Long id);

    Page<BookDtoWithoutCategoryIds> getBooksByCategoryId(Long id, Pageable pageable);
}
