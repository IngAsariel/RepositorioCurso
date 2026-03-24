package com.mx.medicamento.Dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Medicamento {

    @Id
    private Integer idMedicamento;
    private String nombre;
    @Column(name = "LABORATORIO")
    private String laboratorio;
    private Integer precio;
    private Integer stock;

    public Medicamento(){}

    public Medicamento(Integer idMedicamento, String nombre, String laboratorio, Integer precio, Integer stock) {
        this.idMedicamento = idMedicamento;
        this.nombre = nombre;
        this.laboratorio = laboratorio;
        this.precio = precio;
        this.stock = stock;
    }


    public Integer getIdMedicamento() {
        return idMedicamento;
    }



    public void setIdMedicamento(Integer idMedicamento) {
        this.idMedicamento = idMedicamento;
    }



    public String getNombre() {
        return nombre;
    }



    public void setNombre(String nombre) {
        this.nombre = nombre;
    }



    public String getLaboratorio() {
        return laboratorio;
    }



    public void setLaboratorio(String laboratorio) {
        this.laboratorio = laboratorio;
    }



    public Integer getPrecio() {
        return precio;
    }



    public void setPrecio(Integer precio) {
        this.precio = precio;
    }



    public Integer getStock() {
        return stock;
    }



    public void setStock(Integer stock) {
        this.stock = stock;
    }



    @Override
    public String toString() {
        return "Medicamento [idMedicamento=" + idMedicamento + ", nombre=" + nombre + ", laboratorio=" + laboratorio
                + ", precio=" + precio + ", stock=" + stock + "]";
    }

    
}
