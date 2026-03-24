package com.mx.clientestorage.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.clientestorage.DTOs.ClienteRequestDTO;
import com.mx.clientestorage.Service.ClienteStorageService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping(path = "/API/Storage")
@CrossOrigin
public class ClienteStorageController {

    @Autowired
    private ClienteStorageService service;

    @PostMapping("/Agregar")
    public ResponseEntity<?> guardar(@RequestBody ClienteRequestDTO request) {
        return ResponseEntity.status(HttpStatus.OK).body(service.crearCliente(request));
    }
    
}
