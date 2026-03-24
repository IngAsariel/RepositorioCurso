package com.mx.curso.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.curso.Dominio.CursoRoles;

@Repository
public interface ICursoRolesRepository extends JpaRepository<CursoRoles, Integer>{

    public boolean existsByPrivilegio(String privilegio);
}
