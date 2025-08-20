package com.smartagro.repository;

import com.smartagro.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // Optional: Find all orders by user email
    List<Order> findByEmail(String email);
}
