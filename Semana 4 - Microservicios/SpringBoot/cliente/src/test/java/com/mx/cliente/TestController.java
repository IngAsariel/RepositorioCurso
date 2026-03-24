package com.mx.cliente;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
//Indicar al servidor Spring en un puerto aleatorio para evitar conflictos, esta anotacion 
//crea un contexto de prueba completo para la aplicacion
public class TestController {

    @LocalServerPort//Inyecta el puerto asigando cuando se construya el url
    private int port;

    @Autowired
    TestRestTemplate restTemplate;//Permitir enviar solicitudes HTTP simuladas y obtener respuestas

   @Test
    void mensajeRetornoSaludo() throws Exception {
        assertThat(this.restTemplate.getForObject("http://localhost:"+port+"/", String.class))
        .contains("Hola, mundo");
    }

}
