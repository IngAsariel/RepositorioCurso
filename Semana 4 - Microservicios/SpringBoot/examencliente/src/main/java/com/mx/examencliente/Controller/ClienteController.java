package com.mx.examencliente.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.examencliente.DTOs.ClienteResponseDto;
import com.mx.examencliente.Entity.Cliente;
import com.mx.examencliente.Service.ClienteService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/API/Cliente")
@CrossOrigin
public class ClienteController {

    @Autowired
    private ClienteService service;
    @PostMapping
    public ResponseEntity<?> procesoCreado(@Valid @RequestBody Cliente cliente) {
        try {
            ClienteResponseDto response = service.crearCliente(cliente);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
}
