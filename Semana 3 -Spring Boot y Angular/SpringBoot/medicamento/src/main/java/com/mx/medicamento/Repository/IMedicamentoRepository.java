package com.mx.medicamento.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

import com.mx.medicamento.Dominio.Medicamento;
import java.util.List;


public interface IMedicamentoRepository extends JpaRepository<Medicamento, Integer>{


    public List<Medicamento> findByLaboratorio(String laboratorio);
    @Procedure(procedureName = "INCREMENTAR_STOCK")
    public void incrementarStock(@Param("P_ID_MEDICAMENTO") Integer pIdMedicamento, @Param("P_INCREMENTAR") Integer pIncrementar);

    @Procedure(procedureName = "DECREMENTAR_STOCK")
    public void decrementarStock(@Param("P_ID_MEDICAMENTO") Integer pIdMedicamento, @Param("P_DECREMENTAR") Integer pDecrementar);

    @Procedure(procedureName = "ELIMINAR_MEDICAMENTO")
    public void eliminarMedicamento(@Param("P_ID_MEDICAMENTO") Integer pIdMedicamento);

    @Procedure(procedureName = "DESCUENTO_MEDICAMENTO")
    public void descuentoMedicamento(@Param("P_LABORATORIO") String pLaboratorio, @Param("P_DESCUENTO") Integer pDescuento);

}
