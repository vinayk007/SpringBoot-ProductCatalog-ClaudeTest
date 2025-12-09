package org.example.repository;

import org.example.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Find products by name (case-insensitive)
     */
    List<Product> findByNameIgnoreCase(String name);

    /**
     * Find products with price less than or equal to a specific value
     */
    List<Product> findByPriceLessThanEqual(Double price);

    /**
     * Find products with price greater than or equal to a specific value
     */
    List<Product> findByPriceGreaterThanEqual(Double price);
}

