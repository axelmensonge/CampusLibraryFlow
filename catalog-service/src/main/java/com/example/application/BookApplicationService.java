package com.example.application;

import com.example.domain.Book;
import com.example.domain.BusinessException;
import com.example.domain.NotFoundException;
import com.example.infra.mapper.LibraryMapper;
import com.example.infra.persistence.BookRepository;
import com.example.web.book.BookResponse;
import com.example.web.book.CreateBookRequest;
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

    public void decrementStock(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new NotFoundException("Livre introuvable"));

        book.decrementStock();
        bookRepository.save(book);
    }

    public void incrementStock(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new NotFoundException("Livre introuvable"));

        book.incrementStock();
        bookRepository.save(book);
    }
}
