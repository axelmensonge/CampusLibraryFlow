package com.example.library.web.loan;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateLoanRequest(
        @NotNull()
        Long bookId,

        @Email()
        @NotNull()
        String studentEmail,

        @NotNull()
        @Future()
        LocalDate dueDate
) {
}
