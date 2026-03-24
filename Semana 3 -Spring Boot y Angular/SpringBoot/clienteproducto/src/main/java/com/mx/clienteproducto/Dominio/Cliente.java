package com.mx.clienteproducto.Dominio;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Cliente {

    //Declaracion de Parametros
    @Id
    private Integer idCliente;
    private String nombre;
    private String ciudad;
    @OneToMany(mappedBy = "clienteId", cascade = CascadeType.ALL)//Se mapea la variable relacionada con el Pedido
    List<Pedido> listPedido = new ArrayList<>();

    //Declaracion de Constructores
    //Constructor vacio
    public Cliente(){}

    //Constructor parametrizado
    public Cliente(Integer idCliente, String nombre, String ciudad) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.ciudad = ciudad;
    }

    //Declaracion de getters and setters
    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    //Declaracion de nuestro Metodo toString
    @Override
    public String toString() {
        return "Cliente [idCliente=" + idCliente + ", nombre=" + nombre + ", ciudad=" + ciudad + "]";
    }
    
}
