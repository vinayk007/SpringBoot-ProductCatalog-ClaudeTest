package org.example.service;

import org.example.entity.Product;
import org.example.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    /**
     * Create a new product
     */
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    /**
     * Get all products
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Get product by ID
     */
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    /**
     * Update a product
     */
    public Product updateProduct(Long id, Product product) {
        Optional<Product> existingProduct = productRepository.findById(id);
        if (existingProduct.isPresent()) {
            Product prod = existingProduct.get();
            prod.setName(product.getName());
            prod.setDescription(product.getDescription());
            prod.setPrice(product.getPrice());
            prod.setQuantity(product.getQuantity());
            return productRepository.save(prod);
        }
        return null;
    }

    /**
     * Delete a product
     */
    public boolean deleteProduct(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Find products by name
     */
    public List<Product> findProductsByName(String name) {
        return productRepository.findByNameIgnoreCase(name);
    }

    /**
     * Find products by price range
     */
    public List<Product> findProductsByPriceRange(Double minPrice, Double maxPrice) {
        List<Product> minProducts = productRepository.findByPriceGreaterThanEqual(minPrice);
        return minProducts.stream()
                .filter(p -> p.getPrice() <= maxPrice)
                .toList();
    }
}

