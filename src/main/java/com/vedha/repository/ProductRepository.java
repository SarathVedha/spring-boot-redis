package com.vedha.repository;

import com.vedha.entity.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

@Transactional
public interface ProductRepository extends JpaRepository<Product, Long> {

    int deleteProductById(Long productId);
}
