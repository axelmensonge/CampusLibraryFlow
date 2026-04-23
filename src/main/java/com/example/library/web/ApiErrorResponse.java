package com.example.library.web;

import java.time.LocalDate;
import java.util.List;

public record ApiErrorResponse(
        LocalDate timestamp,
        int status,
        String error,
        List<String> details
) {
}
