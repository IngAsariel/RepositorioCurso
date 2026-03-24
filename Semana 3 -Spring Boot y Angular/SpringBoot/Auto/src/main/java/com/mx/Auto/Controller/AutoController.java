package com.mx.Auto.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Auto.Dominio.Auto;
import com.mx.Auto.Service.AutoImplementacion;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping(path = "/api/Autos")
@CrossOrigin("*")

public class AutoController {

    @Autowired
    private AutoImplementacion service;

    @GetMapping(path = "listar")
    public List<Auto> listar() {
        return service.read();
    }

    @PostMapping(path = "guardar")
    public ResponseEntity<String> guardar(@RequestBody Auto auto) { //El ResponseEnity es un envoltorio de la respuesta HTTP que envías desde tu controlador
        try {
            service.create(auto);
            return ResponseEntity.ok("El Auto fue agregado correctamente");
        } catch (EntityNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
    
    @PutMapping(path = "editar")
    public ResponseEntity<String> editar(@RequestBody Auto auto) {
        try {
            service.update(auto);
            return ResponseEntity.ok("El Auto fue editado correctamente");
        } catch (EntityNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping(path = "eliminar")
    public ResponseEntity<String> eliminar(@RequestBody Auto auto){
        try {
            service.delete(auto);
            return ResponseEntity.ok("El Auto ha sido eliminado correctamente");
        } catch (EntityNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
}

    @PostMapping(path = "buscar")
    public ResponseEntity<?> buscar(@RequestBody Auto auto) { //? = Significa cualquier tipo, ya que para este ejemplo podemos devolver un objeto o un String
        try {
            Auto encontrado = service.find(auto);
            return ResponseEntity.ok(encontrado); //Aqui devolvemos un Auto
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage()); // Aqui devuelve un String
        }
    }
    
}
