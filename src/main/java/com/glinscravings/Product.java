package com.glinscravings;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Product entity - represents an inventory item.
 * Maps to the "products" table in MySQL.
 */
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_code", unique = true, nullable = false, length = 20)
    private String productCode;

    @NotBlank(message = "Product name is required")
    @Column(name = "name", nullable = false)
    private String name;

    @NotBlank(message = "Category is required")
    @Column(name = "category", nullable = false)
    private String category;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.00", message = "Price cannot be negative")
    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Min(value = 0, message = "Stock cannot be negative")
    @Column(name = "stock", nullable = false)
    private int stock;

    @Column(name = "expiration_date")
    private LocalDate expirationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ProductStatus status = ProductStatus.AVAILABLE;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    public enum ProductStatus {
        AVAILABLE,
        LOW_STOCK,
        OUT_OF_STOCK,
        NEAR_EXPIRY
    }

    // Default Constructor
    public Product() {}

    // Parameterized Constructor
    public Product(String productCode, String name, String category, BigDecimal price, int stock, LocalDate expirationDate) {
        this.productCode = productCode;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.expirationDate = expirationDate;
        recomputeStatus();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getProductCode() { return productCode; }
    public void setProductCode(String productCode) { this.productCode = productCode; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public int getStock() { return stock; }
    public void setStock(int stock) { 
        this.stock = stock; 
        recomputeStatus(); // Automatically update status when stock changes
    }

    public LocalDate getExpirationDate() { return expirationDate; }
    public void setExpirationDate(LocalDate expirationDate) { 
        this.expirationDate = expirationDate; 
        recomputeStatus(); // Automatically update status when date changes
    }

    public ProductStatus getStatus() { return status; }
    public void setStatus(ProductStatus status) { this.status = status; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    // Logic Methods
    public void recomputeStatus() {
        if (this.stock == 0) {
            this.status = ProductStatus.OUT_OF_STOCK;
            return;
        }
        if (this.stock <= 5) {
            this.status = ProductStatus.LOW_STOCK;
            return;
        }
        if (this.expirationDate != null) {
            long daysLeft = java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), this.expirationDate);
            if (daysLeft >= 0 && daysLeft <= 7) {
                this.status = ProductStatus.NEAR_EXPIRY;
                return;
            }
        }
        this.status = ProductStatus.AVAILABLE;
    }
}