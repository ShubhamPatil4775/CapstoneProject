package com.usk.ecommerce.repository;

import com.usk.ecommerce.entity.Order;

import com.usk.ecommerce.entity.User;
import org.aspectj.weaver.ast.Or;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends MongoRepository<Order,String> {
    List<Order> findByUser(User user);
    Optional<Order> findByIdAndUser(String id, User user);

}
