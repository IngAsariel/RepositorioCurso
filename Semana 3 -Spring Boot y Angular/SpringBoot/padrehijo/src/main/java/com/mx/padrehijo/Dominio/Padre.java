package com.mx.padrehijo.Dominio;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Padre {

    //Declaracion de Parametros
    @Id
    private Integer idPadre;
    private String nombre;
    private String apellido;
    private Integer edad;
    private String trabajo;
    @OneToMany(mappedBy = "padreId", cascade = CascadeType.ALL)//El mappedBy va relacionado con el parametro relacionado, no con el nombre de la COLUMNA
    List<Hijo> list = new ArrayList<>();//Debemos usar una lista ya que este tine una relacion de muchos hijos

    //Declaracion de constructores
    //Constructor vacio
    public Padre(){}

    //Constructor parametrizado
    public Padre(Integer idPadre, String nombre, String apellido, Integer edad, String trabajo) {
        this.idPadre = idPadre;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.trabajo = trabajo;
    }

    //Declaracion de getters and setters
    public Integer getIdPadre() {
        return idPadre;
    }

    public void setIdPadre(Integer idPadre) {
        this.idPadre = idPadre;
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

    public String getTrabajo() {
        return trabajo;
    }

    public void setTrabajo(String trabajo) {
        this.trabajo = trabajo;
    }

    //Declaracion del metodo To String
    @Override
    public String toString() {
        return "Padre [idPadre=" + idPadre + ", nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad
                + ", trabajo=" + trabajo + "]";
    }

}
