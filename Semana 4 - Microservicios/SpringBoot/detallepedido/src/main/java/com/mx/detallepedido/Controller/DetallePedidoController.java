package com.mx.detallepedido.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.detallepedido.DTOs.DetallePedidoRequest;
import com.mx.detallepedido.DTOs.DetallePedidoResponse;
import com.mx.detallepedido.Service.DetallePedidoService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/DetallePedidos")
@CrossOrigin
public class DetallePedidoController {

    @Autowired
    private DetallePedidoService service;

    @PostMapping
    public ResponseEntity<DetallePedidoResponse> guardar(@Valid @RequestBody DetallePedidoRequest request) {
        DetallePedidoResponse response = service.createDP(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<DetallePedidoResponse>> leer() {
        List<DetallePedidoResponse> responses = service.read();
        if(responses.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        
        return ResponseEntity.status(HttpStatus.FOUND).body(responses);
    }

    @PutMapping("/{idDetalle}")
    public ResponseEntity<DetallePedidoResponse> editar(@PathVariable Integer idDetalle, @Valid @RequestBody DetallePedidoRequest request) {
        DetallePedidoResponse response = service.updateDP(idDetalle, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{idDetalle}")
    public ResponseEntity<?> eliminar(@PathVariable Integer idDetalle){
        service.deleteDP(idDetalle);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }
    
    @GetMapping("/{idDetalle}")
    public ResponseEntity<DetallePedidoResponse> buscar(@PathVariable Integer idDetalle) {
        DetallePedidoResponse response = service.findByIdPedidoDetalle(idDetalle);
        return ResponseEntity.status(HttpStatus.FOUND).body(response);
    }
    
    @GetMapping("/listarDetallePedidoPorPedido/{pedidoId}")
    public ResponseEntity<List<DetallePedidoResponse>> findByPedido(@PathVariable Integer pedidoId) {
        List<DetallePedidoResponse> detallePedidoResponses = service.findByPedido(pedidoId);
        return ResponseEntity.ok(detallePedidoResponses);
    }
    
    @GetMapping("/listarDetallePedidoPorProducto/{productoId}")
    public ResponseEntity<?> findByProducto(@PathVariable Integer productoId) {
        List<DetallePedidoResponse> detallePedidoResponses = service.findByProducto(productoId);
        return ResponseEntity.ok(detallePedidoResponses);
    }
    
}
