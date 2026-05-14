package com.glinscravings;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * ProductRepository - all database operations for Products.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Get all active (non-deleted) products
    List<Product> findByActiveTrue();

    // Get active products filtered by category
    List<Product> findByActiveTrueAndCategory(String category);

    // Search by name or product code (case-insensitive)
    @Query("SELECT p FROM Product p WHERE p.active = true AND " +
           "(LOWER(p.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(p.productCode) LIKE LOWER(CONCAT('%', :query, '%')))")
    List<Product> searchByNameOrCode(@Param("query") String query);

    // Find by name
    Optional<Product> findByName(String name);

    // Find by product code
    Optional<Product> findByProductCode(String productCode);

    // Check if product code exists
    boolean existsByProductCode(String productCode);

    // Products with low stock (used for notifications)
    @Query("SELECT p FROM Product p WHERE p.active = true AND p.stock <= 5")
    List<Product> findLowStockProducts();

    // Products expiring within N days (used for notifications)
    @Query("SELECT p FROM Product p WHERE p.active = true AND " +
           "p.expirationDate IS NOT NULL AND " +
           "p.expirationDate BETWEEN :today AND :limitDate")
    List<Product> findNearExpiryProducts(@Param("today") LocalDate today,
                                          @Param("limitDate") LocalDate limitDate);
}