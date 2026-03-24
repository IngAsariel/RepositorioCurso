package com.mx.examencliente.FeignConfig;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

import com.mx.examencliente.DTOs.ClienteResponseDto;
import com.mx.examencliente.Entity.Cliente;

@FeignClient(name = "clientestorage", url = "http://localhost:8020/API/Storage")
public interface ClienteFeign {

    @PostMapping("/Agregar")
    public ClienteResponseDto guardarCliente(Cliente cliente);
}
