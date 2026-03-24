package com.mx.medicamento.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mx.medicamento.Dominio.Medicamento;
import com.mx.medicamento.Service.MedicamentoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping(path = "api/Medicamento")
@CrossOrigin
public class MedicamentoController {

    @Autowired
    private MedicamentoService service;

    @GetMapping
    public ResponseEntity<List<Medicamento>> listar() {
        if(service.read().isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }else{
            return ResponseEntity.ok(service.read());
        }
    }

    @PostMapping("decrementarStock")
    public ResponseEntity<?> decrementarStock(@RequestParam Integer pIdMedicamento, Integer pDecrementar) {
        try {
            service.decrementarStock(pIdMedicamento, pDecrementar);
            return ResponseEntity.status(HttpStatus.OK).body("Se decrementaron un total de "+pDecrementar+" del medicamento con ID "+pIdMedicamento+"");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al decrementar el stock: "+e.getMessage());
        }
    }
    
    @PostMapping("incrementarStock")
    public ResponseEntity<?> incrementarStock(@RequestParam Integer pIdMedicamento, Integer pIncrementar) {
        try {
            service.incrementarStock(pIdMedicamento, pIncrementar);
            return ResponseEntity.status(HttpStatus.OK).body("Se incrementaron un total de "+pIncrementar+" del medicamento con ID "+pIdMedicamento+"");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al incrementar el stock: "+e.getMessage());
        }
    }

    @PostMapping("eliminarMedicamento")
    public ResponseEntity<?> eliminarMedicamento(@RequestParam Integer pIdMedicamento) {
        try {
            service.eliminarMedicamento(pIdMedicamento);
            return ResponseEntity.ok("Se elimino el medicamento con el ID "+pIdMedicamento);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al eliminar el medicamento: "+e.getMessage());
        }
    }

    @PostMapping("descuentoMeciamentoLaboratorio")
    public ResponseEntity<?> descuentoMedicamento(@RequestParam String pLaboratorio, Integer pDescuento) {
        try{
            service.descuentoMedicamento(pLaboratorio, pDescuento);
            return ResponseEntity.ok("El laboratorio "+pLaboratorio+" realizo un descuento a todos sus medicamentos del "+pDescuento+"%");
        }catch(Exception e){
            return ResponseEntity.badRequest().body("Error al hacer el descuento: "+e.getMessage());
        }
    }
    
    
}
