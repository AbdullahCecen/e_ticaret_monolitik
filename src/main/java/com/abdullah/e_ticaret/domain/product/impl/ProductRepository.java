package com.abdullah.e_ticaret.domain.product.impl;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findById(Long id);
    List<Product> findByNameContainingIgnoreCase(String name); // Arama için
}