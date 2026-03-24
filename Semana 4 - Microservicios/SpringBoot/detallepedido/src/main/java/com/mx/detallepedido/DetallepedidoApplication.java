package com.mx.detallepedido;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class DetallepedidoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DetallepedidoApplication.class, args);
	}

}
