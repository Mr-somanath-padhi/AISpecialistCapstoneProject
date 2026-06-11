package com.capstone.ebookstore.repository;

import com.capstone.ebookstore.entity.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PublisherRepository
        extends JpaRepository<Publisher, Long> {
}