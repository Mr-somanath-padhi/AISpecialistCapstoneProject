package com.capstone.ebookstore.repository;

import com.capstone.ebookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository
        extends JpaRepository<Book, Long> {

    List<Book> findByCategoryId(
            Long categoryId
    );

    List<Book> findByPublisherId(
            Long publisherId
    );

    List<Book> findByTitleContainingIgnoreCase(
            String keyword
    );
}