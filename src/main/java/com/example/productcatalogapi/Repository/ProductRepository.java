package com.example.productcatalogapi.Repository;

import com.example.productcatalogapi.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query(value = """
        SELECT p.* FROM product p
        WHERE p.price BETWEEN :minPrice AND :maxPrice""",
            nativeQuery = true)
    List<Product> getAllProducts (double minPrice, double maxPrice);

    @Query(value = """
        SELECT p.* FROM product p
        JOIN category c ON p.category_id = c.id
        WHERE p.price BETWEEN :minPrice AND :maxPrice
        AND c.name = :category""", nativeQuery = true)
    List<Product> getFilteredProducts(String category, double minPrice, double maxPrice);

    Optional<Product> findByName(String name);
}
