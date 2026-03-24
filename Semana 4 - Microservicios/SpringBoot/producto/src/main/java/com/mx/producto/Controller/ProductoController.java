package com.mx.producto.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.producto.DTOs.productoRequest;
import com.mx.producto.DTOs.productoResponse;
import com.mx.producto.Service.ProductoService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping(path = "/Producto")
@CrossOrigin
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<productoResponse> create(@Valid @RequestBody productoRequest request) {
       productoResponse response = service.createProducto(request);
       return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<productoResponse>> read(){
        List<productoResponse> response = service.readProductos();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{idProducto}")
    public ResponseEntity<productoResponse> update(@PathVariable Integer idProducto, 
        @Valid @RequestBody productoRequest request) {
        
        productoResponse response = service.updateProducto(idProducto, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{idProducto}")
    public ResponseEntity<productoResponse> delete(@PathVariable Integer idProducto){
        service.deleteProducto(idProducto);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }

    @GetMapping("/{idProducto}")
    public ResponseEntity<productoResponse> find(@PathVariable Integer idProducto) {
        productoResponse response = service.findProducto(idProducto);
        return ResponseEntity.ok(response);
    }
    
    //-----------------------Ruta para Detalle Pedidos(microservicio Detalle Producto)-----------------------------------
    @GetMapping("/detalles/{productoId}")
    public ResponseEntity<?> listarPorDetalle(@PathVariable Integer productoId) {
        return ResponseEntity.ok(service.productoDetalle(productoId));
    }
    
}
