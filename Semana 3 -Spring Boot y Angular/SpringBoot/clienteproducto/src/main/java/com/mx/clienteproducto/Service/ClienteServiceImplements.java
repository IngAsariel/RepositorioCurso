package com.mx.clienteproducto.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.mx.clienteproducto.Dominio.Cliente;
import com.mx.clienteproducto.Repository.IClienteRepository;

@Service
public class ClienteServiceImplements implements IClienteService{

    @Autowired
    private IClienteRepository repository;

    @Override
    public void create(Cliente cliente) {
        repository.save(cliente);
    }

    @Override
    public List<Cliente> read() {
        return repository.findAll(Sort.by(Direction.ASC, "idCliente"));
    }

    @Override
    public void update(Cliente cliente) {
        repository.save(cliente);
    }

    @Override
    public void delete(Integer idCliente) {
        repository.deleteById(idCliente);
    }

    @Override
    public Cliente find(Integer idCliente) {
        return repository.findById(idCliente).orElse(null);
    }

    //Metodos Personalizados
    public boolean existeCliente(String nombre){
        return repository.existsByNombre(nombre);
    }

    public Cliente findNombreCliente(String nombre){
        return repository.findByNombre(nombre);
    }

    public boolean existeIdCliente(Integer idCliente){
        return repository.existsById(idCliente);
    }
}
