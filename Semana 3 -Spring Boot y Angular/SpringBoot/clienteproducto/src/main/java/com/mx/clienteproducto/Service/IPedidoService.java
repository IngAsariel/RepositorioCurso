package com.mx.clienteproducto.Service;

import java.util.List;

import com.mx.clienteproducto.Dominio.Pedido;

public interface IPedidoService {

    public void create(Pedido pedido);
    
    public List<Pedido> read();

    public void update(Pedido pedido);

    public void delete(Integer idPedido);

    public Pedido find(Integer idPedido);
}
