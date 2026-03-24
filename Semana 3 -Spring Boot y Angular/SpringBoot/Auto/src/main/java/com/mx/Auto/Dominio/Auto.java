package com.mx.Auto.Dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "AUTO_SPRING")
public class Auto {

    //Declaracion de Parametros
    @Id
    private String matricula;

    @Column(columnDefinition = "MARCA")
    private String marca;

    @Column(columnDefinition = "MODELO")
    private String modelo;

    @Column(columnDefinition = "ANIO")
    private Integer anio;

    @Column(columnDefinition = "COLOR")
    private String color;

    @Column(columnDefinition = "CILINDROS")
    private Integer cilindros;

    @Column(columnDefinition = "MOTOR")
    private String motor;

    //Declaracion de Constructores
    //Constructor Vacio
    public Auto(){}

    //Constructor Parametrizado
    public Auto(String matricula, String marca, String modelo, Integer anio, String color, Integer cilindros,
            String motor) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.color = color;
        this.cilindros = cilindros;
        this.motor = motor;
    }

    //Declaracion de Getters and Setters
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getCilindros() {
        return cilindros;
    }

    public void setCilindros(Integer cilindros) {
        this.cilindros = cilindros;
    }

    public String getMotor() {
        return motor;
    }

    public void setMotor(String motor) {
        this.motor = motor;
    }

    //Declaracion del metodo To String
    @Override
    public String toString() {
        return "Auto [matricula=" + matricula + ", marca=" + marca + ", modelo=" + modelo + ", anio=" + anio
                + ", color=" + color + ", cilindros=" + cilindros + ", motor=" + motor + "]";
    }

}
