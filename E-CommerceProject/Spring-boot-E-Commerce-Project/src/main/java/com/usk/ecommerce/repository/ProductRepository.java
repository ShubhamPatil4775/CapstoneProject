package com.usk.ecommerce.repository;

import com.usk.ecommerce.entity.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
    Optional<Product> findByProductNameIgnoreCase(String productName);
    List<Product> findByCategoryIgnoreCase(String category);
    List<Product> findByPriceGreaterThan(double price);
    List<Product> findByPriceBetween(double minPrice,double maxPrice);
    List<Product> findByPriceLessThan(double price);
}
