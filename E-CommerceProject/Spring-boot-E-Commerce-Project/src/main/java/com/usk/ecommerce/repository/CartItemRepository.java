package com.usk.ecommerce.repository;

import com.usk.ecommerce.entity.CartItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends MongoRepository<CartItem,String> {
    List<CartItem> findByCartId(String id);

    Optional<CartItem> findByCartIdAndProductId(String  cartId, String  productId);

    void deleteByCartId(String id);
}
