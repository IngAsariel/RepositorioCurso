package com.mx.clienteproducto.Service;

import java.util.List;

import com.mx.clienteproducto.Dominio.Cliente;

public interface IClienteService {

    public void create(Cliente cliente);

    public List<Cliente> read();

    public void update(Cliente cliente);

    public void delete(Integer idCliente);

    public Cliente find(Integer idCliente);
}
