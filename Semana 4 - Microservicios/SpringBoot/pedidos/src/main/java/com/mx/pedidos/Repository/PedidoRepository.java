package com.mx.pedidos.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.pedidos.Entity.Pedido;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Integer>{

    public List<Pedido> findByClienteId(Integer clienteId);
}
