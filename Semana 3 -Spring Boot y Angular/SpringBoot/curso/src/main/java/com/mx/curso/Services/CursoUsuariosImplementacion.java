package com.mx.curso.Services;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.mx.curso.Dominio.CursoUsuarios;
import com.mx.curso.Repository.ICursoUsuariosRepository;

@Service
public class CursoUsuariosImplementacion implements ICursoUsuariosService{

    @Autowired
    private ICursoUsuariosRepository repository;

    @Override
    public void create(CursoUsuarios cursoUsuarios) {

        LocalDate fechaHoy = LocalDate.now();
        Period edadActual = Period.between(cursoUsuarios.getFechaNacimeinto(), fechaHoy);

        if(repository.existsByNombreAndAppAndApmIgnoreCase(cursoUsuarios.getNombre(), cursoUsuarios.getApp(), cursoUsuarios.getApm())){
            throw new IllegalArgumentException("El usuario que desea agregar ya existe");
        }
        if(edadActual.getYears() < 18){
            throw new IllegalArgumentException("El usuario que desea agregar es menor de 18 anios");
        }

        String correoCreado = cursoUsuarios.getNombre().toLowerCase()+"."+cursoUsuarios.getApp().toLowerCase()+"@enucom.com.mx";
        cursoUsuarios.setCorreo(correoCreado);
        repository.save(cursoUsuarios);

    }

    @Override
    public List<CursoUsuarios> read() {
        return repository.findAll(Sort.by(Direction.ASC,"idUsuario"));
    }

    @Override
    public void update(CursoUsuarios cursoUsuarios) {
        LocalDate fechaHoy = LocalDate.now();
        Period edadActual = Period.between(cursoUsuarios.getFechaNacimeinto(), fechaHoy);
        if(!repository.existsById(cursoUsuarios.getIdUsuario())){
                throw new IllegalArgumentException("El usuario que desea editar no existe");
        }
        if(repository.existsByNombreAndAppAndApmIgnoreCase(cursoUsuarios.getNombre(), cursoUsuarios.getApp(), cursoUsuarios.getApm())){
            throw new IllegalArgumentException("El usuario que desea cambiar ya existe");
        }
        if(edadActual.getYears() < 18){
            throw new IllegalArgumentException("El usuario que desea cambiar su edad es menor de 18 anios");
        }
        String correoCreado = cursoUsuarios.getNombre().toLowerCase()+"."+cursoUsuarios.getApp().toLowerCase()+"@enucom.com.mx";
        cursoUsuarios.setCorreo(correoCreado);
        repository.save(cursoUsuarios);
    }

    @Override
    public void delete(Integer idUsuario) {
        if(repository.existsById(idUsuario)){
            repository.deleteById(idUsuario);
            return;
        }
        throw new IllegalArgumentException("El id del usuario que desea eliminar no existe");
    }

    @Override
    public CursoUsuarios find(Integer idUsuario) {
       if(repository.existsById(idUsuario)){
            return repository.findById(idUsuario).orElse(null);
        }
        throw new IllegalArgumentException("El id del usuario que desea buscar no existe");
    }

    

}
