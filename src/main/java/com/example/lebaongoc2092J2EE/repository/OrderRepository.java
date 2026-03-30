package com.example.lebaongoc2092J2EE.repository;

import com.example.lebaongoc2092J2EE.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
}
