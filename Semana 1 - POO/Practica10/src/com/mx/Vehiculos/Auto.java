package com.mx.Vehiculos;

public class Auto extends Vehiculo{

	//Declaracion de parametros
	private String tipoCombustible;
	
	//Declaracion de constructores
	//Constructor vacio
	public Auto() {}
	
	//Constructor Parametrizado con herencia
	public Auto(String marca, String modelo, int anio, double velocidadActual, String tipoCombustible) {
		super(marca, modelo, anio, velocidadActual);
		this.tipoCombustible = tipoCombustible;
	}

	//Declaracion de getters and setters
	public String getTipoCombustible() {
		return tipoCombustible;
	}

	public void setTipoCombustible(String tipoCombustible) {
		this.tipoCombustible = tipoCombustible;
	}

	
	@Override
	public String toString() {
		return "Auto [getMarca()=" + getMarca() + ", getModelo()=" + getModelo() + ", getAnio()=" + getAnio()
				+ ", getVelocidadActual()=" + getVelocidadActual() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + ", tipoCombustible=" + tipoCombustible + "]\n";
	}

	@Override
	public void calcularConsumo(double km) {
		
		if(km == 12) {
			System.out.println("Su auto es de tipo Gasolina ya que su consumo es de "+km+"km/L\n");
		}else if(km == 20) {
			System.out.println("Su auto es de tipo Hibrido ya que su consumo es de "+km+"km/L\n");
		}else if(km == 50) {
			System.out.println("Su auto es de tipo electrico ya que su consumo es de "+km+"km/J\n");
		}else {
			System.out.println("El consumo de su auto sobre pasa los datos requeridos\n");
		}
	}

}
