package com.mx.pagos.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.pagos.DTOs.PagoRequest;
import com.mx.pagos.DTOs.PagoResponse;
import com.mx.pagos.Service.PagoService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/Pago")
//@CrossOrigin
public class PagoController {

    private final PagoService service;
    
    public PagoController(PagoService service){
        this.service = service;
    }

    //--------------------------CRUD-------------------------------
    @PostMapping
    public ResponseEntity<PagoResponse> guardar(@Valid @RequestBody PagoRequest request) {
        PagoResponse response = service.createPago(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response); 
    }

    @GetMapping
    public ResponseEntity<List<PagoResponse>> listar() {
        List<PagoResponse> lista = service.readPago();
        return ResponseEntity.status(HttpStatus.FOUND).body(lista);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PagoResponse> editar(@PathVariable Integer idPago, @Valid @RequestBody PagoRequest request) {
        PagoResponse encontrar = service.updatePago(idPago, request);
        return ResponseEntity.ok(encontrar);
    }

    @DeleteMapping
    public ResponseEntity<PagoResponse> eliminar(@PathVariable Integer idPago){
        service.deletePago(idPago);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }

    //----------------------METODOS PERSONALIZADOS-------------------------
    @GetMapping("/listarPorPedido/{pedidoId}")
    public ResponseEntity<List<PagoResponse>> listarPedido(@PathVariable Integer pedidoId) {
        List<PagoResponse> pedidos = service.findByPedidoId(pedidoId);
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/{idPago}")
    public ResponseEntity<PagoResponse> buscar(@PathVariable Integer idPago) {
        PagoResponse response = service.findPagoById(idPago);
        return ResponseEntity.status(HttpStatus.FOUND).body(response);
    }
    
    
}
