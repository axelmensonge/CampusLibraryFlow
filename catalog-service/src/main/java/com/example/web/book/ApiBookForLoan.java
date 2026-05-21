package com.example.web.book;

import com.example.application.BookApplicationService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/books")
public class ApiBookForLoan {

    private final BookApplicationService bookApplicationService;

    public ApiBookForLoan(BookApplicationService bookApplicationService) {
        this.bookApplicationService = bookApplicationService;
    }

    @PostMapping("/{bookId}/decrement-stock")
    public void decrementStock(@PathVariable Long bookId) {
        bookApplicationService.decrementStock(bookId);
    }

    @PostMapping("/{bookId}/increment-stock")
    public void incrementStock(@PathVariable Long bookId) {
        bookApplicationService.incrementStock(bookId);
    }
}