package com.mx.Vehiculos;

public class Camion extends Vehiculo{

	//Declaracion de Atributos
	private int capacidadCarga;
	
	//Declaracion de Constructores
	//Constructor vacio
	public Camion() {}
	
	//Constructor parametrizado con herencia
	public Camion(String marca, String modelo, int anio, double velocidadActual, int capacidadCarga) {
		super(marca, modelo, anio, velocidadActual);
		this.capacidadCarga = capacidadCarga;
	}

	//Declaracion de getters and setters
	public int getCapacidadCarga() {
		return capacidadCarga;
	}

	public void setCapacidadCarga(int capacidadCarga) {
		this.capacidadCarga = capacidadCarga;
	}

	//Declaracion del ToString con herencia
	@Override
	public String toString() {
		return "Camion [getMarca()=" + getMarca() + ", getModelo()=" + getModelo() + ", getAnio()=" + getAnio()
				+ ", getVelocidadActual()=" + getVelocidadActual() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + ", capacidadCarga=" + capacidadCarga + "]";
	}

	@Override
	public void calcularConsumo(double km) {
		
		if(capacidadCarga > 10) {
			System.out.println("El camion tiene un consumo de 5km/L\n");
		}else {
			System.out.println("El camion riene un consumo de 10km/L\n");
		}
	}

}
