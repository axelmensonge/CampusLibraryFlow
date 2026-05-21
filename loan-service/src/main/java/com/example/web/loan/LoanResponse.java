package com.example.web.loan;

import java.time.LocalDate;

public record LoanResponse(
        Long id,
        Long bookId,
        String studentEmail,
        LocalDate dueDate,
        String status,
        LocalDate createdAt,
        LocalDate returnedAt
) {
}
