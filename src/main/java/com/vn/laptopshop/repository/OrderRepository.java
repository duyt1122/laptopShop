package com.vn.laptopshop.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vn.laptopshop.domain.Order;
import com.vn.laptopshop.domain.User;

public interface  OrderRepository extends JpaRepository<Order, Long>{
  List<Order> findByUser(User user);
    
}
