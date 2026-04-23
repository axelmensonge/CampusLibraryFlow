package com.example.library.infrastructure.mapper;

import com.example.library.domain.Book;
import com.example.library.domain.Loan;
import com.example.library.web.book.BookResponse;
import com.example.library.web.loan.LoanResponse;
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

    public LoanResponse toLoanResponse(Loan loan) {
        return new LoanResponse(
                loan.getId(),
                loan.getBookId(),
                loan.getStudentEmail(),
                loan.getDueDate(),
                loan.getStatus().name(),
                loan.getCreatedAt(),
                loan.getReturnedAt()
        );
    }
}
