package com.alpsahan.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.alpsahan.dto.OrderCreatedEvent;
import com.alpsahan.service.EventLogService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderConsumer {

    private final EventLogService eventLogService;
	
	@KafkaListener(topics = "${app.kafka.topic.order-created}", groupId = "order-consumer-group")
	public void consume(OrderCreatedEvent event) {
		log.info("Received order event {}", event );
		eventLogService.saveEvent(event);
	}

}
