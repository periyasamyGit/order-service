package com.ecom.orders.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecom.orders.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
