package com.alpsahan.service;

import org.springframework.stereotype.Service;

import com.alpsahan.dto.CreateOrderRequest;
import com.alpsahan.dto.OrderCreatedEvent;
import com.alpsahan.producer.OrderProducer;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
	
	
	private final OrderProducer orderProducer;
	
	public void createOrder(CreateOrderRequest request) {
		
		OrderCreatedEvent event = OrderCreatedEvent.builder()
		        .orderId(request.getOrderId())
		        .productName(request.getProductName())
		        .quantity(request.getQuantity())
		        .price(request.getPrice())
		        .build();
		
		orderProducer.sendOrderCreatedEvent(event);
	}
	

}
