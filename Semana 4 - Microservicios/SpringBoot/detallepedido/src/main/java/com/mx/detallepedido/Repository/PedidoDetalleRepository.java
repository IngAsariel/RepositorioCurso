package com.mx.detallepedido.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.detallepedido.Entity.DetallePedido;

@Repository
public interface PedidoDetalleRepository extends JpaRepository<DetallePedido, Integer>{

    public List<DetallePedido> findByPedidoId(Integer pedidoId);

    public List<DetallePedido> findByProductoId(Integer productoId);
}
