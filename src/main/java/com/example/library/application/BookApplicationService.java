package com.example.library.application;

import com.example.library.domain.Book;
import com.example.library.domain.BusinessException;
import com.example.library.domain.NotFoundException;
import com.example.library.infrastructure.mapper.LibraryMapper;
import com.example.library.infrastructure.persistence.BookRepository;
import com.example.library.web.book.BookResponse;
import com.example.library.web.book.CreateBookRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookApplicationService {

    private final BookRepository bookRepository;
    private final LibraryMapper libraryMapper;

    public BookApplicationService(BookRepository bookRepository, LibraryMapper libraryMapper) {
        this.bookRepository = bookRepository;
        this.libraryMapper = libraryMapper;
    }

    public BookResponse createBook(CreateBookRequest request) {
        bookRepository.findByTitleAndAuthor(request.title(), request.author()).ifPresent(existing -> {
            throw new BusinessException("Un livre avec ce titre et cet auteur existe déjà");
        });

        Book book = Book.create(request.title(), request.author(), request.stock());
        Book saved = bookRepository.save(book);
        return libraryMapper.toBookResponse(saved);
    }

    @Transactional(readOnly = true)
    public BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new NotFoundException("Livre introuvable : " + id));
        return libraryMapper.toBookResponse(book);
    }

    @Transactional(readOnly = true)
    public List<BookResponse> getAll() {
        return bookRepository.findAll().stream().map(libraryMapper::toBookResponse).toList();
    }
}
