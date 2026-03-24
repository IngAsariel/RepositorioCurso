package com.mx.curso.Services;

import java.util.List;

import com.mx.curso.Dominio.CursoRoles;

public interface ICursoRolesService {

    public void create(CursoRoles cursoRoles);

    public List<CursoRoles> read();

    public void update(CursoRoles cursoRoles);

    public void delete(Integer idRol);

    public CursoRoles find(Integer idRol);
}
