package com.alpsahan.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alpsahan.dto.CreateOrderRequest;
import com.alpsahan.service.OrderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
	
	private final OrderService orderService;
	
	@PostMapping
	public ResponseEntity<String> creatOrder(@Valid @RequestBody CreateOrderRequest request){
		
		orderService.createOrder(request);
		return ResponseEntity.ok("Order event sent succesfully");
		
	}

}
