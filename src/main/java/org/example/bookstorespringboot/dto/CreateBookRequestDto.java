package org.example.bookstorespringboot.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.example.bookstorespringboot.validation.Isbn;

@Getter
@Setter
public class CreateBookRequestDto {

    @NotBlank
    private String title;

    @NotBlank
    private String author;

    @NotBlank
    @Isbn
    private String isbn;

    @NotNull
    @Min(0)
    private BigDecimal price;

    private String description;

    private String coverImage;

    @NotEmpty(message = "At least one category must be selected")
    private Set<@NotNull @Positive Long> categoryIds;
}
