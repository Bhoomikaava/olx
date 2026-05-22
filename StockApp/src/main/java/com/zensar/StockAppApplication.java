package com.zensar;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StockAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(StockAppApplication.class, args);
	}

	//creating a object of it
	//whenever you create a bean always only one instance is created, singleton
	//It should be written here itself bcz to use it this should be loaded before the service call 
	//and that happens it you call it or load it before everything
	//It is recommended to write here bcz before scanning any other class this should be scanned
	@Bean
	public ModelMapper getModelMapper() {
		return new ModelMapper();
	}
}
