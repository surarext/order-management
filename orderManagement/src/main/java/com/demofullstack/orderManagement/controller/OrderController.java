package com.demofullstack.orderManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demofullstack.orderManagement.dto.OrderDetailsDto;
import com.demofullstack.orderManagement.dto.ResponseOrderDetailsDto;
import com.demofullstack.orderManagement.service.OrderDetailsService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {

    @Autowired
    OrderDetailsService orderDetailsService;

    @PostMapping("/orders")
    @PreAuthorize("isAuthenticated()")
    public String postOrderDetails(
            @RequestBody OrderDetailsDto request) {

        orderDetailsService.addDetails(request);

        return "successfully added";
    }

    @GetMapping("/allorders")
    @PreAuthorize("isAuthenticated()")
    public List<ResponseOrderDetailsDto> getAllOrders() {

        return orderDetailsService.getAll();
    }
}
