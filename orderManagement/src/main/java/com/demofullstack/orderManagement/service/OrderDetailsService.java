package com.demofullstack.orderManagement.service;

import java.awt.event.ItemEvent;
import java.time.format.DateTimeParseException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demofullstack.orderManagement.dto.OrderDetailsDto;
import com.demofullstack.orderManagement.dto.ResponseOrderDetailsDto;
import com.demofullstack.orderManagement.model.OrderDetails;
import com.demofullstack.orderManagement.repository.OrderRepo;


@Service
public class OrderDetailsService {

    @Autowired
    private OrderRepo orderRepo;

    public void addDetails(OrderDetailsDto request) {

        OrderDetails orderDetails = new OrderDetails();

        orderDetails.setCustomerName(request.getCustomerName());
        orderDetails.setAmount(request.getAmount());
        orderDetails.setProduct(request.getProduct());

        orderRepo.save(orderDetails);
    }

	public List<ResponseOrderDetailsDto> getAll() {
		
		List<OrderDetails> orderDetailsList = orderRepo.findAll();
		List<ResponseOrderDetailsDto> finalList = orderDetailsList.stream().map(item -> {
			ResponseOrderDetailsDto dto = new ResponseOrderDetailsDto();
			dto.setAmount(item.getAmount());
			dto.setCustomerName(item.getCustomerName());
			dto.setProduct(item.getProduct());
			
			return dto;
		}).toList();
		
		return finalList;
	}
}