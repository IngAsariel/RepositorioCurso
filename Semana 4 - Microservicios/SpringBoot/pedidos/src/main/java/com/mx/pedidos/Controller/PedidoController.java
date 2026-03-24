package com.mx.pedidos.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.pedidos.DTOs.PedidoRequest;
import com.mx.pedidos.DTOs.PedidoResponse;
import com.mx.pedidos.Service.PedidoService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/Pedidos")
@CrossOrigin
public class PedidoController {

    @Autowired
    private PedidoService service;

    @PostMapping
    public ResponseEntity<PedidoResponse> create(@Valid @RequestBody PedidoRequest request) {
        PedidoResponse response = service.createP(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponse>> read() {
        List<PedidoResponse> pedidos = service.readP();
        return ResponseEntity.ok(pedidos);
    }
    
    @GetMapping("/listarPorCliente/{clienteId}")
    public ResponseEntity<List<PedidoResponse>> findByCliente(@PathVariable Integer clienteId) {
        List<PedidoResponse> pedidoResponse = service.findByCliente(clienteId);
        return ResponseEntity.ok(pedidoResponse);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PedidoResponse> upadte(@PathVariable Integer id, @Valid @RequestBody PedidoRequest request) {
        PedidoResponse response = service.updateP(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<PedidoResponse> delete(@PathVariable Integer id){
        service.deleteP(id);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }

    //-----------------------Ruta para detalles(microservicio Detalle Pedido)-----------------------------------
    @GetMapping("/detalle/{pedidoId}")
    public ResponseEntity<?> listarDetalles(@PathVariable Integer pedidoId) {
        Map<String, Object> listado = service.detalle(pedidoId);
        return ResponseEntity.status(HttpStatus.FOUND).body(listado);
    }
    
    //-----------------------Ruta para Pagos(microservicio Pago Pedido)-----------------------------------
    @GetMapping("/pagos/{pedidoId}")
    public ResponseEntity<?> listarPorPago(@PathVariable Integer pedidoId) {
        return ResponseEntity.ok(service.pagoDetalle(pedidoId));
    }
    
}
