package com.mx.curso.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.curso.Dominio.CursoUsuarios;


@Repository
public interface ICursoUsuariosRepository extends JpaRepository<CursoUsuarios, Integer>{

    public boolean existsByNombreAndAppAndApmIgnoreCase(String nombre, String app, String apm);
}
