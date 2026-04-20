package com.alpsahan.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@EnableJpaRepositories(basePackages = {"com.alpsahan"})
@EntityScan(basePackages = {"com.alpsahan"})
@ComponentScan(basePackages = {"com.alpsahan"})
@SpringBootApplication
public class OrderConsumerServiceApplicationStarter {

	public static void main(String[] args) {
		SpringApplication.run(OrderConsumerServiceApplicationStarter.class, args);
	}

}
