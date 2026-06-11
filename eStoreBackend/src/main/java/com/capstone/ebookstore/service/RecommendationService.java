package com.capstone.ebookstore.service;

import com.capstone.ebookstore.dto.recommendation.*;
import com.capstone.ebookstore.entity.Book;
import com.capstone.ebookstore.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    private final BookRepository repository;

    public List<RecommendationResponse>
    recommendations(){

        return repository.findAll()
                .stream()
                .limit(10)
                .map(this::map)
                .toList();
    }

    private RecommendationResponse map(
            Book book){

        return RecommendationResponse
                .builder()
                .bookId(book.getId())
                .title(book.getTitle())
                .imageUrl(book.getImageUrl())
                .build();
    }
}