package com.alpsahan.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderCreatedEvent {
	
	private String orderId;
	private String productName;
	private Integer quantity;
	private Double price;

}
