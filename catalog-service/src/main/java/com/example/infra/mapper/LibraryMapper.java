package com.example.infra.mapper;

import com.example.domain.Book;
import com.example.web.book.BookResponse;
import org.springframework.stereotype.Component;

@Component
public class LibraryMapper {

    public BookResponse toBookResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getStock()
        );
    }
}
