package com.mx.cliente.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller//Es igual que restcontroller, porque nos permite generar un controlador con endpoints
//para consumir, pero en general se usa cuando queremos retornar vistas HTML, y se usa 
//generalmente con Thymeleaf
public class PruebasController {

    @RequestMapping("/")
    public @ResponseBody String saludos(){
        return "Hola, mundo";
    }
}
