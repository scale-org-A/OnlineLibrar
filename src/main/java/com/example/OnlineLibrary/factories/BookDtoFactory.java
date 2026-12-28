package com.example.OnlineLibrary.factories;

import com.example.OnlineLibrary.dto.BookDTO;
import com.example.OnlineLibrary.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookDtoFactory {

    public BookDTO createBookDto(Book book) {
        BookDTO bookDto = new BookDTO();
        bookDto.setAuthorId(book.getId());
        bookDto.setTitle(book.getTitle());
        bookDto.setAuthorName(book.getAuthor().getName());
        bookDto.setAuthorSurname(book.getAuthor().getSurname());
        return bookDto;
    }



}
