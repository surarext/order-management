package com.demofullstack.orderManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseOrderDetailsDto {

	private String customerName;
	private double amount;
	String product;
}
