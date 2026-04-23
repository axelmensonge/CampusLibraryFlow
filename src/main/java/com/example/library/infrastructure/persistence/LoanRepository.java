package com.example.library.infrastructure.persistence;

import com.example.library.domain.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByStudentEmail(String studentEmail);
}
