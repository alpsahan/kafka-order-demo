package com.alpsahan.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = {"com.alpsahan"})
@SpringBootApplication
public class OrderProducerServiceApplicationStarter {

	public static void main(String[] args) {
		SpringApplication.run(OrderProducerServiceApplicationStarter.class, args);
	}

}
