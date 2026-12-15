package org.example.bookstorespringboot.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.bookstorespringboot.dto.BookDtoWithoutCategoryIds;
import org.example.bookstorespringboot.dto.CategoryDto;
import org.example.bookstorespringboot.dto.CreateCategoryRequestDto;
import org.example.bookstorespringboot.dto.UpdateCategoryRequestDto;
import org.example.bookstorespringboot.exception.CategoryAlreadyExistsException;
import org.example.bookstorespringboot.exception.EntityNotFoundException;
import org.example.bookstorespringboot.mapper.BookMapper;
import org.example.bookstorespringboot.mapper.CategoryMapper;
import org.example.bookstorespringboot.model.Category;
import org.example.bookstorespringboot.repository.CategoryRepository;
import org.example.bookstorespringboot.service.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    private final BookMapper bookMapper;

    @Override
    @Transactional(readOnly = true)
    public Page<CategoryDto> findAll(Pageable pageable) {
        return categoryRepository.findAll(pageable)
                .map(categoryMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryDto getById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Category with id " + id + " not found"));

        return categoryMapper.toDto(category);
    }

    @Override
    @Transactional
    public CategoryDto save(CreateCategoryRequestDto createCategoryRequestDto) {
        if (categoryRepository.existsByName(createCategoryRequestDto.name())) {
            throw new CategoryAlreadyExistsException(
                    "Category with name " + createCategoryRequestDto.name() + " already exists");
        }

        Category category = categoryMapper.toEntity(createCategoryRequestDto);
        return categoryMapper.toDto(categoryRepository.save(category));
    }

    @Override
    @Transactional
    public CategoryDto update(Long id, UpdateCategoryRequestDto updateCategoryRequestDto) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Category with id " + id + " not found"
                ));

        categoryMapper.updateCategoryFromDto(updateCategoryRequestDto, category);
        return categoryMapper.toDto(categoryRepository.save(category));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Category with id " + id + " not found"
                ));

        categoryRepository.delete(category);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookDtoWithoutCategoryIds> getBooksByCategoryId(Long id, Pageable pageable) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Category with ID " + id + " not found"
                ));

        return categoryRepository.findAllByCategoryId(category.getId(), pageable)
                .map(bookMapper::toDtoWithoutCategories);
    }
}
