package org.example.bookstorespringboot.mapper;

import java.util.Set;
import java.util.stream.Collectors;
import org.example.bookstorespringboot.config.MapperConfig;
import org.example.bookstorespringboot.dto.BookDto;
import org.example.bookstorespringboot.dto.CreateBookRequestDto;
import org.example.bookstorespringboot.dto.UpdateBookRequestDto;
import org.example.bookstorespringboot.model.Book;
import org.example.bookstorespringboot.model.Category;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(config = MapperConfig.class)
public interface BookMapper {

    @Mapping(target = "categoryNames", source = "categories")
    BookDto toDto(Book book);

    @Mapping(target = "categories", ignore = true)
    Book toModel(CreateBookRequestDto createBookRequestDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "categories", ignore = true)
    void updateBookDto(UpdateBookRequestDto updateBookRequestDto, @MappingTarget Book book);

    default Set<String> mapCategories(Set<Category> categories) {
        if (categories == null) {
            return Set.of();
        }

        return categories.stream()
                .map(Category::getName)
                .collect(Collectors.toSet());
    }
}
