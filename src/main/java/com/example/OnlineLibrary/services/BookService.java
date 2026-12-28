package com.example.OnlineLibrary.services;

import com.example.OnlineLibrary.dto.BookDTO;
import com.example.OnlineLibrary.entity.Author;
import com.example.OnlineLibrary.entity.Book;
import com.example.OnlineLibrary.exception.BadRequestException;
import com.example.OnlineLibrary.exception.ResourceNotFoundException;
import com.example.OnlineLibrary.factories.BookDtoFactory;
import com.example.OnlineLibrary.repositories.AuthorRepository;
import com.example.OnlineLibrary.repositories.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service

public class BookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookDtoFactory bookDtoFactory;

    @Transactional
    public BookDTO createBook(BookDTO bookDTO) {

        if (bookDTO.getAuthorId() != null) {
            throw new BadRequestException("необходимо указать id автора");
        }
        if (bookDTO.getTitle() == null) {
            throw new BadRequestException("название надо книге дать");
        }

        Author author = authorRepository.findById(bookDTO.getAuthorId())
                .orElseThrow(()-> new ResourceNotFoundException("Не найден автор с таким id"));

        Book book = new Book();
        book.setTitle(bookDTO.getTitle());
        bookDTO.setAuthorName(author.getName());
        bookDTO.setAuthorSurname(author.getSurname());
        book.setAuthor(author);
        author.getBooks().add(book);
        bookRepository.save(book);
        return bookDTO;
    }

    public Optional<BookDTO> getBookById(Long id) {
       if (!bookRepository.existsById(id)) {
           throw new ResourceNotFoundException("нет такой книги по айди");
       }
        return bookRepository.findById(id).map(bookDtoFactory::createBookDto).stream().findFirst();

    }

    public List<BookDTO> getBooksByTitle(String title) {
        if (title.isEmpty()) {
            throw new BadRequestException("строка не может быть пустой");
        }
        if(bookRepository.findBookByTitle(title) == null) {
            throw new ResourceNotFoundException("нет такой книги");
        }
        List <BookDTO> books = bookRepository.findBookByTitle(title).stream().map(bookDtoFactory::createBookDto).toList();
        return books;
    }

    public List<List<BookDTO>> getBooksByAuthorName(String authorName) {
        if (authorName.isEmpty()) {
            throw new BadRequestException("имя автора не может быть пустым");
        }
        if( authorRepository.findByName(authorName) == null) {
            throw new ResourceNotFoundException("нет такого автора");
        }
        List<Author> authors = authorRepository.findByName(authorName);
        List<List<BookDTO>> books = new ArrayList<>();
        for (Author author : authors) {
            books.add(
                    author.getBooks().stream().map(bookDtoFactory::createBookDto).toList());
        }
        return books;


    }

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository, BookDtoFactory bookDtoFactory) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.bookDtoFactory = bookDtoFactory;
    }
}
