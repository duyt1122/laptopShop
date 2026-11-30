package com.vn.laptopshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vn.laptopshop.domain.Order;

public interface  OrderRepository extends JpaRepository<Order, Long>{
    
}
