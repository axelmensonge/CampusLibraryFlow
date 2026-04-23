package com.example.library.web.book;

public record BookResponse(
        Long id,
        String title,
        String author,
        int stock
) {
}
