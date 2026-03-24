package com.mx.padrehijo.Dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Hijo {

    //Declaracion de Parametros
    @Id
    private Integer idHijo;
    private String nombre;
    @Column(name = "APPELIDO")
    private String apellido;
    private Integer edad;
    private String hobbie;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "PADRE_ID")
    private Padre padreId;//Parametro relacionado con la entidad padre

    //Declaracion de Constructores
    //Constructor vacio
    public Hijo(){}

    //Constructor Parametrizado
    public Hijo(Integer idHijo, String nombre, String apellido, Integer edad, String hobbie, Padre padreId) {
        this.idHijo = idHijo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.hobbie = hobbie;
        this.padreId = padreId;
    }

    //Declaracion de Getters and Setters
    public Integer getIdHijo() {
        return idHijo;
    }

    public void setIdHijo(Integer idHijo) {
        this.idHijo = idHijo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public String getHobbie() {
        return hobbie;
    }

    public void setHobbie(String hobbie) {
        this.hobbie = hobbie;
    }

    public Padre getPadreId() {
        return padreId;
    }

    public void setPadreId(Padre padreId) {
        this.padreId = padreId;
    }

    //Declaracion del metodo toString
    @Override
    public String toString() {
        return "Hijo [idHijo=" + idHijo + ", nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad
                + ", hobbie=" + hobbie + ", padreId=" + padreId + "]";
    }

    
}