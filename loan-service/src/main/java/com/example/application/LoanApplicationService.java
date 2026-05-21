package com.example.application;

import com.example.domain.Loan;
import com.example.domain.NotFoundException;
import com.example.infra.client.CatalogClient;
import com.example.infra.mapper.LoanMapper;
import com.example.infra.persistence.LoanRepository;
import com.example.web.loan.CreateLoanRequest;
import com.example.web.loan.LoanResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class LoanApplicationService {

    private final LoanRepository loanRepository;
    private final CatalogClient catalogClient;
    private final LoanMapper loanMapper;

    public LoanApplicationService(LoanRepository loanRepository,
                                  CatalogClient catalogClient,
                                  LoanMapper loanMapper) {
        this.loanRepository = loanRepository;
        this.catalogClient = catalogClient;
        this.loanMapper = loanMapper;
    }

    public LoanResponse createLoan(CreateLoanRequest request) {
        catalogClient.decrementStock(request.bookId());

        Loan loan = Loan.create(
                request.bookId(),
                request.studentEmail(),
                request.dueDate()
        );

        Loan saved = loanRepository.save(loan);
        return loanMapper.toLoanResponse(saved);
    }

    public LoanResponse returnLoan(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new NotFoundException("Prêt introuvable"));

        loan.markAsReturned();
        catalogClient.incrementStock(loan.getBookId());

        Loan saved = loanRepository.save(loan);
        return loanMapper.toLoanResponse(saved);
    }

    @Transactional(readOnly = true)
    public LoanResponse getLoanById(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow(() -> new NotFoundException("Prêt introuvable : " + loanId));
        return loanMapper.toLoanResponse(loan);
    }

    @Transactional(readOnly = true)
    public List<LoanResponse> getLoanByStudent(String studentEmail) {
        return loanRepository.findByStudentEmail(studentEmail)
                .stream()
                .map(loanMapper::toLoanResponse)
                .toList();
    }
}
