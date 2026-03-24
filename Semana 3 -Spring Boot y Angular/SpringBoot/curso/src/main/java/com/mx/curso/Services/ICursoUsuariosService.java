package com.mx.curso.Services;

import java.util.List;

import com.mx.curso.Dominio.CursoUsuarios;

public interface ICursoUsuariosService {

    public void create(CursoUsuarios cursoUsuarios);

    public List<CursoUsuarios> read();

    public void update(CursoUsuarios cursoUsuarios);

    public void delete(Integer idUsuario);

    public CursoUsuarios find(Integer idUsuario);
}
