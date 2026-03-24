package com.mx.clientestorage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ClientestorageApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClientestorageApplication.class, args);
	}

}
