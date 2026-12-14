package org.example.bookstorespringboot.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.bookstorespringboot.dto.CategoryDto;
import org.example.bookstorespringboot.dto.CreateCategoryRequestDto;
import org.example.bookstorespringboot.dto.UpdateCategoryRequestDto;
import org.example.bookstorespringboot.exception.CategoryAlreadyExistsException;
import org.example.bookstorespringboot.exception.EntityNotFoundException;
import org.example.bookstorespringboot.mapper.CategoryMapper;
import org.example.bookstorespringboot.model.Category;
import org.example.bookstorespringboot.repository.CategoryRepository;
import org.example.bookstorespringboot.service.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public Page<CategoryDto> findAll(Pageable pageable) {
        return categoryRepository.findAll(pageable)
                .map(categoryMapper::toDto);
    }

    @Override
    public CategoryDto getById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Category with id " + id + " not found"));

        return categoryMapper.toDto(category);
    }

    @Override
    public CategoryDto save(CreateCategoryRequestDto createCategoryRequestDto) {
        if (categoryRepository.existsByName(createCategoryRequestDto.name())) {
            throw new CategoryAlreadyExistsException(
                    "Category with name " + createCategoryRequestDto.name() + " already exists");
        }

        Category category = categoryMapper.toEntity(createCategoryRequestDto);
        return categoryMapper.toDto(categoryRepository.save(category));
    }

    @Override
    public CategoryDto update(Long id, UpdateCategoryRequestDto updateCategoryRequestDto) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Category with id " + id + " not found"
                ));

        categoryMapper.updateCategoryDto(updateCategoryRequestDto, category);
        return categoryMapper.toDto(categoryRepository.save(category));
    }

    @Override
    public void deleteById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Category with id " + id + " not found"
                ));

        categoryRepository.delete(category);
    }
}
