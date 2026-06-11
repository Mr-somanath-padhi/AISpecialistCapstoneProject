package com.capstone.ebookstore.service;

import com.capstone.ebookstore.dto.book.BookResponse;
import com.capstone.ebookstore.entity.Book;
import com.capstone.ebookstore.exception.ResourceNotFoundException;
import com.capstone.ebookstore.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    public List<BookResponse> getAllBooks() {

        return bookRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public BookResponse getBook(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Book not found"));

        return mapToResponse(book);
    }

    public List<BookResponse> getBooksByCategory(
            Long categoryId) {

        return bookRepository
                .findByCategoryId(categoryId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<BookResponse> getRelatedBooks(
            Long bookId) {

        Book book =
                bookRepository.findById(bookId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Book not found"));

        return bookRepository
                .findByCategoryId(
                        book.getCategory().getId()
                )
                .stream()
                .filter(
                        b -> !b.getId().equals(bookId)
                )
                .limit(5)
                .map(this::mapToResponse)
                .toList();
    }

    private BookResponse mapToResponse(
            Book book) {

        return BookResponse.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .description(book.getDescription())
                .price(book.getPrice())
                .stock(book.getStock())
                .imageUrl(book.getImageUrl())
                .category(
                        book.getCategory() != null
                                ? book.getCategory().getName()
                                : null
                )
                .publisher(
                        book.getPublisher() != null
                                ? book.getPublisher().getName()
                                : null
                )
                .build();
    }
}