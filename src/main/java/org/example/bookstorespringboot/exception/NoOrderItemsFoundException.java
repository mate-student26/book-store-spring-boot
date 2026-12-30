package org.example.bookstorespringboot.exception;

public class NoOrderItemsFoundException extends RuntimeException {
    public NoOrderItemsFoundException(String message) {
        super(message);
    }
}
