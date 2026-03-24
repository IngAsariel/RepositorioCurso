package com.mx.medicamento.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.mx.medicamento.Dominio.Medicamento;
import com.mx.medicamento.Repository.IMedicamentoRepository;

@Service
public class MedicamentoService {

    @Autowired
    private IMedicamentoRepository repository;

    public List<Medicamento> read(){
        return repository.findAll(Sort.by(Direction.ASC,"idMedicamento"));
    }

    public void incrementarStock(Integer pIdMedicamento, Integer pIncrementar) {
        if (pIdMedicamento == null) {
            throw new IllegalArgumentException("El ID del medicamento no puede ser nulo");
        }
        if (pIncrementar == null || pIncrementar <= 0) {
            throw new IllegalArgumentException("El incremento de stock debe ser mayor a 0");
        }
        if (!repository.existsById(pIdMedicamento)) {
            throw new IllegalArgumentException("El medicamento con ID " + pIdMedicamento + " no existe");
        }
        repository.incrementarStock(pIdMedicamento, pIncrementar);
    }

    public void decrementarStock(Integer pIdMedicamento, Integer pDecrementar) {
        if (pIdMedicamento == null) {
            throw new IllegalArgumentException("El ID del medicamento ingresado no puede ser nulo");
        }
        if (pDecrementar == null || pDecrementar <= 0) {
            throw new IllegalArgumentException("La cantidad a decrementar debe ser mayor a 0");
        }
        if (!repository.existsById(pIdMedicamento)) {
            throw new IllegalArgumentException("El medicamento con ID " + pIdMedicamento + " no existe");
        }
        repository.decrementarStock(pIdMedicamento, pDecrementar);
    }

    public void eliminarMedicamento(Integer pIdMedicamento){
        if(pIdMedicamento == null){
            throw new IllegalArgumentException("El id del medicamento no puede ser nulo");
        }
        if (!repository.existsById(pIdMedicamento)) {
            throw new IllegalArgumentException("El medicamento con ID " + pIdMedicamento + " no existe");
        }
        repository.eliminarMedicamento(pIdMedicamento);
    }

    public void descuentoMedicamento(String pLaboratorio, Integer pDescuento){
        if (pLaboratorio == null || pLaboratorio.isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar un laboratorio válido");
        }
        if (pDescuento < 0 || pDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe ser mayor a 0 y menor o igual a 100");
        }
        
        List<Medicamento> medicamentos = repository.findByLaboratorio(pLaboratorio);
        if (medicamentos.isEmpty()) {
            throw new IllegalArgumentException("El laboratorio ingresado no existe en la base de datos");
        }
        repository.descuentoMedicamento(pLaboratorio, pDescuento);
    }
}
