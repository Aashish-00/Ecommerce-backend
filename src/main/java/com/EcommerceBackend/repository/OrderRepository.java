package com.EcommerceBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.EcommerceBackend.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
