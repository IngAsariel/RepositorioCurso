package com.mx.clientestorage.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.clientestorage.DTOs.ClienteRequestDTO;
import com.mx.clientestorage.DTOs.ClienteResponse;
import com.mx.clientestorage.Entity.ClienteStorage;
import com.mx.clientestorage.Repository.ClienteRepository;

@Service
public class ClienteStorageService {

    @Autowired
    private ClienteRepository repository;

    public ClienteResponse crearCliente(ClienteRequestDTO request){
        ClienteStorage cliente = new ClienteStorage();
        cliente.setOperacion(request.getOperacion());
        cliente.setImporte(request.getImporte());
        cliente.setCliente(request.getCliente());
        cliente.setReferencia(Integer.valueOf((int)(Math.random() * 900000) + 100000));
        cliente.setEstatus("Aprobada");

        ClienteStorage guardado = repository.save(cliente);
        return mapToResponse(guardado);

    }

    public ClienteResponse mapToResponse(ClienteStorage cliente){
        return ClienteResponse.builder()
            .idCliente(cliente.getIdCliente())
            .estatus(cliente.getEstatus())
            .referencia(cliente.getReferencia())
            .operacion(cliente.getOperacion())
            .build();
    }
}
