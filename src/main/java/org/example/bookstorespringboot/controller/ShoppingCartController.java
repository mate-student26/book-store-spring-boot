package org.example.bookstorespringboot.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.example.bookstorespringboot.dto.AddBookToCartRequestDto;
import org.example.bookstorespringboot.dto.CartItemDto;
import org.example.bookstorespringboot.dto.ShoppingCartDto;
import org.example.bookstorespringboot.dto.UpdateBookQuantityRequestDto;
import org.example.bookstorespringboot.service.CartItemService;
import org.example.bookstorespringboot.service.ShoppingCartService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.AccessDeniedException;

@Tag(name = "Shopping cart controller", description = "Manage shopping cart")
@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class ShoppingCartController {

    private final ShoppingCartService shoppingCartService;
    private final CartItemService cartItemService;

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get shopping cart", description = "Get shopping cart")
    public ShoppingCartDto getShoppingCart() throws AccessDeniedException {
        return shoppingCartService.getShoppingCart();
    }

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Add cart item", description = "Add cart item")
    @ResponseStatus(HttpStatus.CREATED)
    public CartItemDto addCartItem(
            @RequestBody @Valid AddBookToCartRequestDto addBookToCartRequestDto)
            throws AccessDeniedException {
        return cartItemService.addBookToCart(addBookToCartRequestDto);
    }

    @PutMapping("/cart-items/{cartItemId}")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Update cart item", description = "Update cart item")
    public CartItemDto updateCartItem(
            @PathVariable Long cartItemId,
            @RequestBody @Valid UpdateBookQuantityRequestDto updateBookQuantity)
            throws AccessDeniedException {
        return cartItemService.updateBookInCart(cartItemId, updateBookQuantity);
    }

    @DeleteMapping("/cart-items/{cartItemId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Delete cart item", description = "Delete cart item")
    public void deleteCartItem(
            @PathVariable @Positive Long cartItemId) throws AccessDeniedException {
        cartItemService.deleteBookInCart(cartItemId);
    }
}
