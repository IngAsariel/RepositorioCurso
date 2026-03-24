package com.mx.cliente.RestConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration//Es una anotacion que indica que mi clase es un flujo de configuracion y contiene beans
//para configurar otras clases, se deve usar la anotacion de Bean
public class RestTemplateConfig {

    @Bean
    RestTemplate restTemplate(){
        return new RestTemplate();
    }
    /*RestTemplate es una clase que me permitira ser un cliente HTTP y hacer peticiones HTTP
    y asi lograr la comunicacion asicrona, donde desde el microservicio de cliente hare peticiones HTTP
    a mi microservicio de Pedido y asi cumplir con la arquitectura de microservicios,
    podre visualizar la informacion de pedido desde Cliente, logrando ver una relacion entre microservicios */

}
