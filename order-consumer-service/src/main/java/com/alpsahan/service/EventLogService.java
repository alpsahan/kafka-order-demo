package com.alpsahan.service;

import org.springframework.stereotype.Service;

import com.alpsahan.dto.OrderCreatedEvent;
import com.alpsahan.entity.EventLog;
import com.alpsahan.repository.EventLogRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventLogService {
	
	private final EventLogRepository eventLogRepository;
	
	
	public void saveEvent(OrderCreatedEvent event) {
		
		EventLog eventLog = EventLog.builder()
				.orderId(event.getOrderId())
				.productName(event.getProductName())
				.quantity(event.getQuantity())
				.price(event.getPrice())
				.build();
		
		eventLogRepository.save(eventLog);
	}

}
