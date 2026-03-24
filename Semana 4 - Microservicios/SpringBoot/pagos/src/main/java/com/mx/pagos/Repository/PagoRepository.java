package com.mx.pagos.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.pagos.Entity.Pago;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Integer>{

    public List<Pago> findByPedidoId(Integer pedidoId);
}
