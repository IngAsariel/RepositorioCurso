package com.mx.clienteproducto.Dominio;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Pedido {

    //Declaracion de Parametros
    @Id
    private Integer idPedido;
    private LocalDate fecha;
    private Integer monto;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CLIENTE_ID")
    private Cliente clienteId;//Parametro relacionado con el Cliente

    //Declaracion de Constructores
    //Constructor Vacio
    public Pedido(){}

    //Constructor parametrizado
    public Pedido(Integer idPedido, LocalDate fecha, Integer monto, Cliente clienteId) {
        this.idPedido = idPedido;
        this.fecha = fecha;
        this.monto = monto;
        this.clienteId = clienteId;
    }

    //Declaracion de Getters and setters
    public Integer getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Integer getMonto() {
        return monto;
    }

    public void setMonto(Integer monto) {
        this.monto = monto;
    }

    public Cliente getClienteId() {
        return clienteId;
    }

    public void setClienteId(Cliente clienteId) {
        this.clienteId = clienteId;
    }

    //Declaracion del metodo toString
    @Override
    public String toString() {
        return "Pedido [idPedido=" + idPedido + ", fecha=" + fecha + ", monto=" + monto + ", clienteId=" + clienteId
                + "]";
    }


}
