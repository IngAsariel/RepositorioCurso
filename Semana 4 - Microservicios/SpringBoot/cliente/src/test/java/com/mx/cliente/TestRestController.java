package com.mx.cliente;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mx.cliente.Controller.ClienteController;
import com.mx.cliente.DTOs.clienteRequest;
import com.mx.cliente.DTOs.clienteResponse;
import com.mx.cliente.Entity.Cliente;
import com.mx.cliente.Service.ClienteService;

@WebMvcTest(ClienteController.class)
public class TestRestController {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ClienteService service;

    @Test
    void testListarClientes() throws Exception{
        //Crear objetos simulados
        Cliente cl1 = new Cliente(1, "Gabriel", "Jimenez", "taquitos@gmail.com", "1027651890", "Libertadores", "Revolucion", "2043", null);
        Cliente cl2 = new Cliente(2, "Jesus", "Mendez", "mendez719@gmail.com", "5671927659", "Mariposas", "Las gaviotas", "380", null);

        List<Cliente> clientes = List.of(cl1, cl2);

        List<clienteResponse> clientesResponse = clientes.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    

        //simulacion: el ClienteService nos devulve la lista de clientes
        when(service.readClientes()).thenReturn(clientesResponse);

        //convertir en JSON
        ObjectMapper objectMapper = new ObjectMapper();
        String listaJson = objectMapper.writeValueAsString(clientesResponse);

        //Realizar la petiion al endpoint listar
        this.mockMvc.perform(get("/Cliente"))
            .andDo(print())//imprime en consola la lista de clientes
            .andExpect(status().isOk())//verifica que el status sea 200
            .andExpect(content().json(listaJson));//verifica que la respuesta en JSON sea la esperada
    }

    @Test
    void testCrearCliente() throws Exception {
        
        clienteRequest request = clienteRequest.builder()
                .nombre("Carlos")
                .apellido("Ramirez")
                .email("carlos.ramirez@gmail.com")
                .telefono("5551234567")
                .calle("AV Hidalgo")
                .colonia("Centro")
                .numero("101")
                .build();

        // clienteResponse response = clienteResponse.builder()
        //         .idCliente(1)
        //         .nombre("Carlos")
        //         .apellido("Ramirez")
        //         .email("carlos.ramirez@gmail.com")
        //         .telefono("5551234567")
        //         .calle("AV Hidalgo")
        //         .colonia("Centro")
        //         .numero("101")
        //         .build();
        Cliente cliente = new Cliente();
        cliente.setNombre(request.getNombre());
        cliente.setApellido(request.getApellido());
        cliente.setEmail(request.getEmail());
        cliente.setTelefono(request.getTelefono());
        cliente.setCalle(request.getCalle());
        cliente.setColonia(request.getColonia());
        cliente.setNumero(request.getNumero());

        when(service.createCliente(any(clienteRequest.class))).thenReturn(mapToResponse(cliente));

        ObjectMapper objectMapper = new ObjectMapper();
        String requestJson = objectMapper.writeValueAsString(request);
        String responseJSON = objectMapper.writeValueAsString(mapToResponse(cliente));

        this.mockMvc.perform(post("/Cliente")
            .contentType("application/json")
            .content(requestJson))
            .andDo(print())
            .andExpect(status().isCreated())
            .andExpect(content().json(responseJSON));
    }

    @Test
    void testEditarCliente() throws Exception {

        clienteRequest request = clienteRequest.builder()
                .nombre("Carlos Felipe")
                .apellido("Ramirez Lopez")
                .email("carlos.editado@gmail.com")
                .telefono("5559876543")
                .calle("AV Reforma")
                .colonia("Centro")
                .numero("202")
                .build();

        Cliente clienteEditado = new Cliente();
        clienteEditado.setIdCliente(1);
        clienteEditado.setNombre(request.getNombre());
        clienteEditado.setApellido(request.getApellido());
        clienteEditado.setEmail(request.getEmail());
        clienteEditado.setTelefono(request.getTelefono());
        clienteEditado.setCalle(request.getCalle());
        clienteEditado.setColonia(request.getColonia());
        clienteEditado.setNumero(request.getNumero());

        clienteResponse response = mapToResponse(clienteEditado);

        when(service.updateCliente(eq(1), any(clienteRequest.class))).thenReturn(response);

        ObjectMapper objectMapper = new ObjectMapper();
        String requestJson = objectMapper.writeValueAsString(request);
        String responseJson = objectMapper.writeValueAsString(response);

        this.mockMvc.perform(put("/Cliente/{idCliente}", 1)
                .contentType("application/json")
                .content(requestJson))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().json(responseJson));
    }

    @Test
    void testFindCliente() throws Exception {
        Cliente cliente = new Cliente(1, "Gabriel", "Jimenez", "taquitos@gmail.com","1027651890", "Libertadores", "Revolucion", "2043", null);

        clienteResponse response = mapToResponse(cliente);

        when(service.findCliente(eq(1))).thenReturn(response);

        ObjectMapper objectMapper = new ObjectMapper();
        String responseJson = objectMapper.writeValueAsString(response);

        this.mockMvc.perform(get("/Cliente/{idCliente}", 1))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().json(responseJson));
    }

    @Test
    void testEliminarCliente() throws Exception {
        //Do nothing: simula un borrado en el servicio
        doNothing().when(service).deleteCliente(eq(1));

        this.mockMvc.perform(delete("/Cliente/{idCliente}", 1))
            .andDo(print())
            .andExpect(status().isAccepted());
    }


    //Seguimos usando el metodo para convertir de una entidad a un DTO
    private clienteResponse mapToResponse(Cliente cliente) {
        return clienteResponse.builder()
                .idCliente(cliente.getIdCliente())
                .nombre(cliente.getNombre())
                .apellido(cliente.getApellido())
                .email(cliente.getEmail())
                .telefono(cliente.getTelefono())
                .calle(cliente.getCalle())
                .colonia(cliente.getColonia())
                .numero(cliente.getNumero())
                .build();
    }
    
}
