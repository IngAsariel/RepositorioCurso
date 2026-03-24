package com.mx.curso.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.mx.curso.Dominio.CursoRoles;
import com.mx.curso.Repository.ICursoRolesRepository;

@Service
public class CursoRolesImplementacion implements ICursoRolesService{

    @Autowired
    private ICursoRolesRepository repository;

    @Override
    public void create(CursoRoles cursoRoles) {
       if(repository.existsByPrivilegio(cursoRoles.getPrivilegio())){
        throw new IllegalArgumentException("El privilegio que desea agregar ya existe");
       }
       repository.save(cursoRoles);
    }

    @Override
    public List<CursoRoles> read() {
        return repository.findAll(Sort.by(Direction.ASC,"idRol"));
    }

    @Override
    public void update(CursoRoles cursoRoles) {
        if(!repository.existsById(cursoRoles.getIdRol())){
            throw new IllegalArgumentException("El privilegio que desea editar no existe");
        }
        if(repository.existsByPrivilegio(cursoRoles.getPrivilegio())){
        throw new IllegalArgumentException("El privilegio al que desea cambiar ya existe");
       }
       repository.save(cursoRoles);
    }

    @Override
    public void delete(Integer idRol) {
        if(!repository.existsById(idRol)){
            throw new IllegalArgumentException("El rol que desea eliminar no existe");
        }
        repository.deleteById(idRol);
    }

    @Override
    public CursoRoles find(Integer idRol) {
        if(repository.existsById(idRol)){
            return repository.findById(idRol).orElse(null);
        }
        throw new IllegalArgumentException("El rol que desea buscar no existe");
    }

}
