package com.mx.Vehiculos;

public class Motocicleta extends Vehiculo{

	//Declaracion de atributos
	private int cilindraje;
	
	//Declaracion de constructores
	//Constructor vacio
	public Motocicleta() {}
	
	//Constructor parametrizado con herencia
	public Motocicleta(String marca, String modelo, int anio, double velocidadActual, int cilindraje) {
		super(marca, modelo, anio, velocidadActual);
		this.cilindraje = cilindraje;
	}

	//Declaracion de getters and setters
	public int getCilindraje() {
		return cilindraje;
	}

	public void setCilindraje(int cilindraje) {
		this.cilindraje = cilindraje;
	}

	//Declaracion de ToString con herencia
	@Override
	public String toString() {
		return "Motocicleta [getMarca()=" + getMarca() + ", getModelo()=" + getModelo() + ", getAnio()=" + getAnio()
				+ ", getVelocidadActual()=" + getVelocidadActual() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + ", cilindraje=" + cilindraje + "]\n";
	}

	@Override
	public void calcularConsumo(double km) {
		
		if(cilindraje > 250) {
			System.out.println("La motocicleta tiene un consumo es de 25km/L\n");
		}else {
			System.out.println("La motocicleta tiene un consumo es de 40km/L\n");
		}
	}

}
