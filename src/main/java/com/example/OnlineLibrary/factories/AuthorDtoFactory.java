package com.example.OnlineLibrary.factories;

import com.example.OnlineLibrary.dto.AuthorDto;
import com.example.OnlineLibrary.entity.Author;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class AuthorDtoFactory {

    private final BookDtoFactory bookDtoFactory;

    public AuthorDtoFactory(BookDtoFactory bookDtoFactory) {
        this.bookDtoFactory = bookDtoFactory;
    }

    public AuthorDto createAuthorDto(Author author) {
        AuthorDto authorDto = new AuthorDto();
        authorDto.setAuthorName(author.getName());
        authorDto.setAuthorSurname(author.getSurname());
        if(!author.getBooks().isEmpty()) {
            authorDto.setBooks(author.getBooks().stream().map(bookDtoFactory::createBookDto).toList());
        }
        return authorDto;
    }
}
