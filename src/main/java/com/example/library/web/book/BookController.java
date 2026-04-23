package com.example.library.web.book;

import com.example.library.application.BookApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
@Tag(name = "Books")
public class BookController {

    private final BookApplicationService bookApplicationService;

    public BookController(BookApplicationService bookApplicationService) {
        this.bookApplicationService = bookApplicationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un livre")
    public BookResponse createBook(@Valid @RequestBody CreateBookRequest request) {
        return bookApplicationService.createBook(request);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un livre par son identifiant")
    public BookResponse getBookById(@PathVariable Long id) {
        return bookApplicationService.getBookById(id);
    }

    @GetMapping
    @Operation(summary = "Lister les livres")
    public List<BookResponse> getAll() {
        return bookApplicationService.getAll();
    }
}
