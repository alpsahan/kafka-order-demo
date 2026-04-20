package com.alpsahan.producer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.alpsahan.dto.OrderCreatedEvent;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class OrderProducer {
	
	private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;
	
	@Value("${app.kafka.topic.order-created}")
	private String orderCratedTopic;
	
	public void sendOrderCreatedEvent(OrderCreatedEvent event) {
		kafkaTemplate.send(orderCratedTopic,event.getOrderId(),event);
	}

}
