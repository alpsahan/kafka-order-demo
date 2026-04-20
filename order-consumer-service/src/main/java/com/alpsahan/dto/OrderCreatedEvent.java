package com.alpsahan.dto;

import lombok.Data;

@Data
public class OrderCreatedEvent {
	
	private String orderId;
	private String productName;
	private Integer quantity;
	private Double price;

}
