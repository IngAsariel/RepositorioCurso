package com.mx.curso.Dominio;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;


@Entity
@Table(name = "CURSO_USUARIOS")
public class CursoUsuarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idUsuario;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "El nombre solo puede contener letras de la a-z")
    private String nombre;

    @NotBlank(message = "El apellido paterno no puede estar vacío")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "El apellido paterno solo puede contener letras de la a-z")
    private String app;

    @NotBlank(message = "El apellido materno no puede estar vacío")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "El apellido pmaterno solo puede contener letras de la a-z")
    private String apm;

    @NotBlank(message = "El sexo no puede estar vacío")
    private String sexo;

    private String correo;

    @Column(name = "FECHA_NACIMIENTO")
    @NotNull(message = "La fecha de nacimiento no puede ser nula")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaNacimiento;
    
    @Column(name = "FECHA_CREACION")
    @NotNull(message = "La fecha de creación no puede ser nula")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaCreacion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ROL_ID")
    private CursoRoles rolId;

    public CursoUsuarios(){}

    public CursoUsuarios(Integer idUsuario, String nombre, String app, String apm, String sexo, String correo,
            LocalDate fechaNacimiento, LocalDate fechaCreacion, CursoRoles rolId) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.app = app;
        this.apm = apm;
        this.sexo = sexo;
        this.correo = correo;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaCreacion = fechaCreacion;
        this.rolId = rolId;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApp() {
        return app;
    }

    public void setApp(String app) {
        this.app = app;
    }

    public String getApm() {
        return apm;
    }

    public void setApm(String apm) {
        this.apm = apm;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public LocalDate getFechaNacimeinto() {
        return fechaNacimiento;
    }

    public void setFechaNacimeinto(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public CursoRoles getRolId() {
        return rolId;
    }

    public void setRolId(CursoRoles rolId) {
        this.rolId = rolId;
    }

    @Override
    public String toString() {
        return "CursoUsuarios [idUsuario=" + idUsuario + ", nombre=" + nombre + ", app=" + app + ", apm=" + apm
                + ", sexo=" + sexo + ", correo=" + correo + ", fechaNacimeinto=" + fechaNacimiento + ", fechaCreacion="
                + fechaCreacion + ", rolId=" + rolId + "]";
    }

}
