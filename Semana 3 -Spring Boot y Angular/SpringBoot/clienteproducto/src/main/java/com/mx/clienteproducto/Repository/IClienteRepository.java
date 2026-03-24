package com.mx.clienteproducto.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.clienteproducto.Dominio.Cliente;

@Repository
public interface IClienteRepository extends JpaRepository<Cliente, Integer>{

    //Metodos Personalizados
    public boolean existsByNombre(String Nombre);

    public boolean existsById(Integer idCliente);

    public Cliente findByNombre(String nombre);
}
