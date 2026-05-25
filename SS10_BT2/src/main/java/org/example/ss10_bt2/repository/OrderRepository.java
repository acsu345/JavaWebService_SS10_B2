package org.example.ss10_bt2.repository;

import org.example.ss10_bt2.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
