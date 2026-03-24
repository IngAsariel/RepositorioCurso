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

import com.mx.curso.Dominio.CursoRoles;
import com.mx.curso.Services.CursoRolesImplementacion;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping(path = "api/CursoRoles")
@CrossOrigin
public class CursoRolesController {

    @Autowired
    private CursoRolesImplementacion service;

    @GetMapping("listar")
    public ResponseEntity<List<CursoRoles>> crear() {
        if(service.read().isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
            return ResponseEntity.status(HttpStatus.OK).body(service.read());
    }

    @PostMapping("guardar")
    public ResponseEntity<?> guardar(@Valid @RequestBody CursoRoles cursoRoles, BindingResult result) {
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
            service.create(cursoRoles);
            return ResponseEntity.ok("Rol creado correctamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
}

    @PutMapping("editar")
    public ResponseEntity<?> editar(@Valid @RequestBody CursoRoles cursoRoles, BindingResult result) {
        try {
            if (result.hasErrors()) {
                Map<String, String> errors = new HashMap<>();
                result.getFieldErrors().forEach(error ->
                    errors.put(error.getField(), error.getDefaultMessage())
                );
                return ResponseEntity.badRequest().body(errors);
            }
            service.update(cursoRoles);
            return ResponseEntity.ok("El rol se ha editado correctamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
    }

    @DeleteMapping("eliminar/{idRol}")
    public ResponseEntity<?> eliminar(@PathVariable Integer idRol) {
        try {
            service.delete(idRol);
            return ResponseEntity.ok("El rol se ha eliminado correctamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
    }
    
    @GetMapping("buscar/{idRol}")
    public ResponseEntity<?> buscar(@PathVariable Integer idRol) {
        try {
            return ResponseEntity.ok(service.find(idRol));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
    }
}
