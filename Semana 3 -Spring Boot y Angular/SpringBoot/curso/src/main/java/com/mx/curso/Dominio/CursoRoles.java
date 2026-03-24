package com.mx.curso.Dominio;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "CURSO_ROLES")
public class CursoRoles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//indica que el id se generara solo
    private Integer idRol;
    @NotBlank(message = "El privilegio no puede estar vacío")
    private String privilegio;
    @OneToMany(mappedBy = "rolId", cascade = CascadeType.ALL)
    List<CursoUsuarios> list = new ArrayList<>();
    
    public CursoRoles(){}

    public CursoRoles(Integer idRol, String privilegio) {
        this.idRol = idRol;
        this.privilegio = privilegio;
    }

    public Integer getIdRol() {
        return idRol;
    }

    public void setIdRol(Integer idRol) {
        this.idRol = idRol;
    }

    public String getPrivilegio() {
        return privilegio;
    }

    public void setPrivilegio(String privilegio) {
        this.privilegio = privilegio;
    }

    @Override
    public String toString() {
        return "CursoRoles [idRol=" + idRol + ", privilegio=" + privilegio + "]";
    }

}
