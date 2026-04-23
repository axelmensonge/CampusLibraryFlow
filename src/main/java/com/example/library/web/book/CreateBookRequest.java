package com.example.library.web.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CreateBookRequest(
        @NotBlank()
        String title,

        @NotBlank()
        String author,

        @Positive()
        int stock
) {
}
