package com.mx.Auto.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.Auto.Dominio.Auto;
import com.mx.Auto.Repository.IAutoRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class AutoImplementacion implements IAutoService{

    @Autowired
    private IAutoRepository repository;

    @Override
    public List<Auto> read() {
        return (List<Auto>) repository.findAll();
    }

    @Override
    public void create(Auto auto) {
        if(repository.existsById(auto.getMatricula())){
            throw new EntityNotFoundException("El auto que desea agregar ya existe");//Throw:indica que se lanza una excepcion
        }
        repository.save(auto);
    }

    @Override
    public void update(Auto auto) {
        if(!repository.existsById(auto.getMatricula())){
            throw new EntityNotFoundException("El auto que desea editar no existe");
        }
        repository.save(auto);
    }

    @Override
    public void delete(Auto auto) {
        if(!repository.existsById(auto.getMatricula())){
            throw new EntityNotFoundException("El auto que desea eliminar no existe");
        }
        repository.delete(auto);
    }

    @Override
    public Auto find(Auto auto) {
        if(!repository.existsById(auto.getMatricula())){
            throw new EntityNotFoundException("El auto que desea buscar no existe");
        }
        return repository.findById(auto.getMatricula()).orElse(null);
    }

}
