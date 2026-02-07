package com.karan.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.karan.model.entity.Order;

public interface OrderRepo extends MongoRepository<Order, Long> {
}
