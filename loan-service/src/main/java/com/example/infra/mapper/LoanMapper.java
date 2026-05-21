package com.example.infra.mapper;

import com.example.domain.Loan;
import com.example.web.loan.LoanResponse;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {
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
