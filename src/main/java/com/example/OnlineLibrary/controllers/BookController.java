package com.example.OnlineLibrary.controllers;

import com.example.OnlineLibrary.dto.BookDTO;
import com.example.OnlineLibrary.services.BookService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class BookController {

    private final BookService bookService;

    @PostMapping("/admin/books/add")
    @PreAuthorize("hasRole('ADMIN')")
    public BookDTO createBook(@RequestBody BookDTO bookDTO) {
        return bookService.createBook(bookDTO);
    }

    @GetMapping("/books/{id}")
    public Optional<BookDTO> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    @GetMapping("/books")
    public List<BookDTO> getBooksByTitle(@RequestParam String title) {
        return bookService.getBooksByTitle(title);
    }

    @GetMapping("/booksByAuthor")
    public List<List<BookDTO>> getBooksByAuthor(@RequestParam String author) {
        return bookService.getBooksByAuthorName(author);
    }

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
}
