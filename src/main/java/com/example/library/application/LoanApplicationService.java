package com.example.library.application;

import com.example.library.domain.Book;
import com.example.library.domain.Loan;
import com.example.library.domain.NotFoundException;
import com.example.library.infrastructure.mapper.LibraryMapper;
import com.example.library.infrastructure.persistence.BookRepository;
import com.example.library.infrastructure.persistence.LoanRepository;
import com.example.library.web.loan.CreateLoanRequest;
import com.example.library.web.loan.LoanResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class LoanApplicationService {

    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final LibraryMapper libraryMapper;

    public LoanApplicationService(LoanRepository loanRepository,
                                  BookRepository bookRepository,
                                  LibraryMapper libraryMapper) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
        this.libraryMapper = libraryMapper;
    }

    public LoanResponse createLoan(CreateLoanRequest request) {
        Book book = bookRepository.findById(request.bookId())
                .orElseThrow(() -> new NotFoundException("Livre introuvable : " + request.bookId()));

        book.decrementStock();
        Loan loan = Loan.create(book.getId(), request.studentEmail(), request.dueDate());

        Loan savedLoan = loanRepository.save(loan);
        bookRepository.save(book);

        return libraryMapper.toLoanResponse(savedLoan);
    }

    public LoanResponse returnLoanById(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new NotFoundException("Prêt introuvable : " + loanId));

        Book book = bookRepository.findById(loan.getBookId())
                .orElseThrow(() -> new NotFoundException("Livre introuvable : " + loan.getBookId()));

        loan.markAsReturned();
        book.incrementStock();

        loanRepository.save(loan);
        bookRepository.save(book);

        return libraryMapper.toLoanResponse(loan);
    }

    @Transactional(readOnly = true)
    public LoanResponse getLoanById(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow(() -> new NotFoundException("Prêt introuvable : " + loanId));
        return libraryMapper.toLoanResponse(loan);
    }

    @Transactional(readOnly = true)
    public List<LoanResponse> getLoanByStudent(String studentEmail) {
        return loanRepository.findByStudentEmail(studentEmail)
                .stream()
                .map(libraryMapper::toLoanResponse)
                .toList();
    }
}
