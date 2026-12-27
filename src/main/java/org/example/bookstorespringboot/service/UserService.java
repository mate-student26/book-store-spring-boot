package org.example.bookstorespringboot.service;

import java.nio.file.AccessDeniedException;
import org.example.bookstorespringboot.dto.UserRegistrationRequestDto;
import org.example.bookstorespringboot.dto.UserResponseDto;
import org.example.bookstorespringboot.model.User;

public interface UserService {

    UserResponseDto register(UserRegistrationRequestDto userRegistrationRequestDto);

    User getCurrentUser() throws AccessDeniedException;
}
