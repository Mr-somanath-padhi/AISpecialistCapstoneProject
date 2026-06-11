package com.capstone.ebookstore.controller;

import com.capstone.ebookstore.dto.book.BookResponse;
import com.capstone.ebookstore.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
@CrossOrigin(
        origins = "http://localhost:4200"
)
public class BookController {

    private final BookService service;

    @GetMapping
    public List<BookResponse> getAllBooks() {

        return service.getAllBooks();
    }

    @GetMapping("/{id}")
    public BookResponse getBook(
            @PathVariable Long id) {

        return service.getBook(id);
    }

    @GetMapping("/category/{id}")
    public List<BookResponse>
    getBooksByCategory(
            @PathVariable Long id) {

        return service.getBooksByCategory(id);
    }

    @GetMapping("/related/{id}")
    public List<BookResponse>
    getRelatedBooks(
            @PathVariable Long id) {

        return service.getRelatedBooks(id);
    }
}