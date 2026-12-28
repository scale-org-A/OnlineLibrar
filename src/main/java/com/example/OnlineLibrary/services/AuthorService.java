package com.example.OnlineLibrary.services;

import com.example.OnlineLibrary.dto.AuthorDto;
import com.example.OnlineLibrary.entity.Author;
import com.example.OnlineLibrary.exception.ResourceNotFoundException;
import com.example.OnlineLibrary.factories.AuthorDtoFactory;
import com.example.OnlineLibrary.repositories.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthorService {
    private final AuthorRepository authorRepository;
    private final AuthorDtoFactory authorDtoFactory;

    public AuthorDto createAuthor(AuthorDto authorDto) {
        Author author = new Author();
        if (authorDto.getAuthorName() == null && authorDto.getAuthorSurname() == null) {
            throw new IllegalArgumentException("Author name or surname cannot be null");
        }

        author.setName(authorDto.getAuthorName());
        author.setSurname(authorDto.getAuthorSurname());
        authorRepository.save(author);
        return authorDto;
    }

    public AuthorDto getAuthorById(Long id) {
        return authorRepository.findById(id)
                .map(authorDtoFactory::createAuthorDto)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
    }
    public AuthorService(AuthorRepository authorRepository, AuthorDtoFactory authorDtoFactory) {
        this.authorRepository = authorRepository;
        this.authorDtoFactory = authorDtoFactory;
    }
}
