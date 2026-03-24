package com.mx.celular.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mx.celular.Dominio.Celular;

@Repository
public interface ICelularRepository extends JpaRepository<Celular, Integer>{

    public boolean existsByMarcaAndModeloIgnoreCase(String marca, String modelo);

    //Consumo de procedimientos almacenados: hacer un descuento a todos los celulares
    @Procedure(procedureName = "APLICAR_DESCUENTO")//Anotacion que nos ayuda a mapear el procedimiento dentro de la base de datos
    //para poder utilizarlo
    public void aplicarDescuento(@Param("P_DESCUENTO") Integer pDescuento);
}
