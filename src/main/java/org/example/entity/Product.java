package org.example.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Product details")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "The unique identifier for the product", example = "1")
    private Long id;

    @Column(nullable = false)
    @Schema(description = "The name of the product", example = "Laptop", required = true)
    private String name;

    @Column(nullable = false)
    @Schema(description = "The description of the product", example = "High-performance laptop", required = true)
    private String description;

    @Column(nullable = false)
    @Schema(description = "The price of the product", example = "999.99", required = true)
    private Double price;

    @Column(nullable = false)
    @Schema(description = "The quantity of the product in stock", example = "5", required = true)
    private Integer quantity;

    @Column(name = "created_at", nullable = false, updatable = false)
    @Schema(description = "The timestamp when the product was created", example = "1702000000000")
    private Long createdAt;

    @Column(name = "updated_at")
    @Schema(description = "The timestamp when the product was last updated", example = "1702000000000")
    private Long updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = System.currentTimeMillis();
        updatedAt = System.currentTimeMillis();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = System.currentTimeMillis();
    }
}

