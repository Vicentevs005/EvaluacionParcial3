package com.example.sistema_descuentos.descuentos_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class DescuentosServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(DescuentosServiceApplication.class, args);
	}

}
