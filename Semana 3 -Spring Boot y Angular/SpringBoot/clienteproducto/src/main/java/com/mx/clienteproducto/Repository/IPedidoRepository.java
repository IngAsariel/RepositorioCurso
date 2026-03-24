package com.mx.clienteproducto.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mx.clienteproducto.Dominio.Pedido;

@Repository
public interface IPedidoRepository extends JpaRepository<Pedido, Integer>{

    //Query Personalizado
    @Query("SELECT p FROM Pedido p WHERE p.fecha = :fecha")

    public List<Pedido> findByFecha(@Param("fecha") LocalDate fecha);
}
