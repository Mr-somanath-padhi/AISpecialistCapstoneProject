package com.capstone.ebookstore.repository;

import com.capstone.ebookstore.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AddressRepository
        extends JpaRepository<Address, Long> {

    List<Address> findByUserId(
            Long userId
    );

}