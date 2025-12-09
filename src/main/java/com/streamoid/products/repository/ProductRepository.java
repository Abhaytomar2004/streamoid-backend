package com.streamoid.products.repository;

import com.streamoid.products.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, String> {
    List<Product> findByBrandIgnoreCase(String brand);
    List<Product> findByColorIgnoreCase(String color);
    List<Product> findByPriceBetween(Integer min, Integer max);
}
