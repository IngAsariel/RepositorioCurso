package com.mx.celular.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.celular.Dominio.Celular;
import com.mx.celular.Service.CelularService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping(path = "api/Celular")
@CrossOrigin
public class CelularController {

    @Autowired
    private CelularService service;

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Celular celular){
        boolean encontrado = service.existCelular(celular.getMarca(), celular.getModelo());
        if(encontrado == true){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("El celular "+celular.getMarca()+ " "+celular.getModelo()+ " ya esta registrado");
        }else{
            service.create(celular);
            return ResponseEntity.ok("El celular "+celular.getMarca()+ " "+celular.getModelo()+ "ha sigo agregado correctamente");
        }
    }

    @GetMapping
    public ResponseEntity<List<Celular>> listarCelular() {
        if(service.read().isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }else{
            return ResponseEntity.ok(service.read());
        }
    }

    @PutMapping
    public ResponseEntity<?> editar(@RequestBody Celular celular) {
        service.update(celular);
        return ResponseEntity.status(HttpStatus.OK).body("El celular se actualizo correctamente");
    }

    @DeleteMapping("/{idCelular}")
    public ResponseEntity<?> eliminar(@PathVariable Integer idCelular){
        service.delete(idCelular);
        return ResponseEntity.ok("Se elimino correctamente el celular");
    }
    
    @GetMapping("/{idCelular}")
    public ResponseEntity<?> buscar(@PathVariable Integer idCelular) {
        return ResponseEntity.ok(service.find(idCelular));
    }
    
    @PostMapping("/aplicarDescuento")
    public ResponseEntity<?> aplicarDescuento(@RequestParam Integer pDescuento){
        try{
        service.aplicarDescuento(pDescuento);
        return ResponseEntity.ok("Descuento del "+pDescuento+"% aplicado exitosamente");
        }catch (Exception e){
            return ResponseEntity.badRequest().body("Error al aplicar el descuento: " +e.getMessage());//con el Exception e recupero el mensaje que realize en el servicio
        }
    }
}
