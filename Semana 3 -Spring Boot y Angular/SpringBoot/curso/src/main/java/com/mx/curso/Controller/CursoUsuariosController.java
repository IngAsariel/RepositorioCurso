package com.mx.curso.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.curso.Dominio.CursoUsuarios;
import com.mx.curso.Services.CursoUsuariosImplementacion;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping(path = "api/CursoUsuarios")
@CrossOrigin
public class CursoUsuariosController {

    @Autowired
    private CursoUsuariosImplementacion service;

    @GetMapping("listar")
    public ResponseEntity<List<CursoUsuarios>> listar() {
        if(service.read().isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(service.read());
    }
    
    @PostMapping("guardar")
    public ResponseEntity<?> guardar(@Valid @RequestBody CursoUsuarios cursoUsuarios, BindingResult result) {
        try {
            // Validación de campos
            if (result.hasErrors()) {
                Map<String, String> errors = new HashMap<>();
                result.getFieldErrors().forEach(error ->
                    errors.put(error.getField(), error.getDefaultMessage())
                );
                return ResponseEntity.badRequest().body(errors);
            }

            // Si no hay errores, se guarda el rol
            service.create(cursoUsuarios);
            return ResponseEntity.ok("Usuario creado correctamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error inesperado: " + e.getMessage());
        }
    }
    
    @PutMapping("editar")
    public ResponseEntity<?> editar(@Valid @RequestBody CursoUsuarios cursoUsuarios, BindingResult result) {
        try {
            // Validación de campos
            if (result.hasErrors()) {
                Map<String, String> errors = new HashMap<>();
                result.getFieldErrors().forEach(error ->
                    errors.put(error.getField(), error.getDefaultMessage())
                );
                return ResponseEntity.badRequest().body(errors);
            }

            // Si no hay errores, se guarda el rol
            service.update(cursoUsuarios);
            return ResponseEntity.ok("El usuario se ha editado correctamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error inesperado: " + e.getMessage());
        }
    }

    @DeleteMapping("eliminar/{idUsuario}")
    public ResponseEntity<?> eliminar(@Valid @PathVariable Integer idUsuario){
        try {
            service.delete(idUsuario);
            return ResponseEntity.ok("El Usuario se ha eliminado correctamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error inesperado: " + e.getMessage());
        }
    }

    @GetMapping("buscar/{idUsuario}")
    public ResponseEntity<?> buscar(@Valid @PathVariable Integer idUsuario) {
        try {
            return ResponseEntity.ok(service.find(idUsuario));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
    }
    
}
