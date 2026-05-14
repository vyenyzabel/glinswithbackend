package com.glinscravings;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByOrderDateOrderByOrderDateDesc(LocalDate orderDate);
    List<Order> findByOrderDateBetweenOrderByOrderDateDesc(LocalDate start, LocalDate end);
    List<Order> findAllByOrderByOrderDateDesc();
    List<Order> findByStatusOrderByIdAsc(Order.OrderStatus status);
    List<Order> findByStatusNotOrderByIdAsc(Order.OrderStatus status);
}
