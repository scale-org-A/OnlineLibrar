package com.example.OnlineLibrary.controllers;

import com.example.OnlineLibrary.dto.AuthorDto;
import com.example.OnlineLibrary.entity.Author;
import com.example.OnlineLibrary.repositories.AuthorRepository;
import com.example.OnlineLibrary.services.AuthorService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api")
public class AuthorController {
    private final AuthorService authorService;

    @PostMapping("/admin/authors/add")
    @PreAuthorize("hasRole('ADMIN')")
    public AuthorDto addAuthor(@RequestBody AuthorDto authorDto) {
        authorService.createAuthor(authorDto);
        return authorDto;
    }

    @GetMapping("/authors/{id}")
    public AuthorDto getAuthorById(@PathVariable Long id) {
        return authorService.getAuthorById(id);
    }




    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }
}
