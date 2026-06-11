package com.capstone.ebookstore.repository;

import com.capstone.ebookstore.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository
        extends JpaRepository<Order, Long> {

    List<Order> findByUserIdOrderByOrderDateDesc(
            Long userId
    );

    List<Order> findByUserId(Long userId);

}