package com.demofullstack.orderManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demofullstack.orderManagement.model.OrderDetails;

public interface OrderRepo extends JpaRepository<OrderDetails, Long> {

}