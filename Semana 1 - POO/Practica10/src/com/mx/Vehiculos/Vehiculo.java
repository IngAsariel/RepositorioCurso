package com.mx.Vehiculos;

public abstract class Vehiculo {

	//Declaracion de Atributos
	private String marca;
	private String modelo;
	private int anio;
	private double velocidadActual;
	
	//Declaracion de Constructores
	//Constructor Vacio
	public Vehiculo() {}

	//Constructor parametrizado
	public Vehiculo(String marca, String modelo, int anio, double velocidadActual) {
		super();
		this.marca = marca;
		this.modelo = modelo;
		this.anio = anio;
		this.velocidadActual = velocidadActual;
	}

	
	//Declaracion de Getters and Setters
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

	public int getAnio() {
		return anio;
	}

	public void setAnio(int anio) {
		this.anio = anio;
	}

	public double getVelocidadActual() {
		return velocidadActual;
	}

	public void setVelocidadActual(double velocidadActual) {
		this.velocidadActual = velocidadActual;
	}
	
	//Declaracion de Metodos personalizados
	//Metodos Concretos 
	public void acelerar(double incremento) {
		System.out.println("Esta incrementando su velocidad a " +incremento);
	}
	
	public void frenar(double decremento) {
		System.out.println("Esta decrementando su velocidad a " +decremento);
	}
	
	//Metodo Abstracto
	public abstract void calcularConsumo(double km);
}
