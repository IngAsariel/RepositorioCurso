package com.mx.clienteproducto.Controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mx.clienteproducto.Dominio.Pedido;
import com.mx.clienteproducto.Service.PedidoServiceImplementacion;

@RestController
@RequestMapping(path = "api/Pedido")
@CrossOrigin
public class PedidoController {

    @Autowired
    private PedidoServiceImplementacion service;

    @GetMapping
    public ResponseEntity<?> read(){
        if(service.read().isEmpty()){
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(service.read());
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Pedido pedido){
        service.create(pedido);
        return ResponseEntity.ok("Se guardo con exito");
    }

    @PutMapping
    public ResponseEntity<?> edit(@RequestBody Pedido pedido){
        service.update(pedido);
        return ResponseEntity.ok("Edicion exitosa");

    }

    @DeleteMapping("/{idPedido}")
    public ResponseEntity<?> delete(@PathVariable Integer idPedido){
        service.delete(idPedido);
        return ResponseEntity.ok("Eliminacion exitosa");
    }

    @GetMapping("/{idPedido}")
    public ResponseEntity<?> find(@PathVariable Integer idPedido){
        return ResponseEntity.ok(service.find(idPedido));
    }

    @GetMapping("buscarPorFecha")
    public ResponseEntity<?> buscarPorHobbie(@RequestParam LocalDate fecha){
        return ResponseEntity.ok(service.listByFecha(fecha));
    }
}
