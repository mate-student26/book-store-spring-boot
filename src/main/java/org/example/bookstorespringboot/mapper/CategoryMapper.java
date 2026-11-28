package org.example.bookstorespringboot.mapper;

import org.example.bookstorespringboot.config.MapperConfig;
import org.example.bookstorespringboot.dto.CategoryDto;
import org.example.bookstorespringboot.model.Category;
import org.mapstruct.Mapper;

@Mapper(config = MapperConfig.class)
public interface CategoryMapper {

    CategoryDto toDto(Category category);
    Category toEntity(CategoryDto categoryDto);
}
