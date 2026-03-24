package com.mx.Cuentas;

public class Cuenta {

	//Declaracion de Atributos
	protected String titular;
	protected double cantidad;
		
	//Constructor Vacio
	public Cuenta() {}

	//Constructor Parametrizado
	public Cuenta(String titular, double cantidad) {
		super();
		this.titular = titular;
		if(cantidad < 0) {
			cantidad = 0;
		}
		this.cantidad = cantidad;
	}

	//Declaracion de getters and setters
	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public double getCantidad() {
		return cantidad;
	}

	public void setCantidad(double cantidad) {
		this.cantidad = cantidad;
	}

	//Declaracion de ToString
	@Override
	public String toString() {
		return "Cuenta [titular=" + titular + ", cantidad=" + cantidad + "]";
	}
	
	//Metodo personalizado
	public void mostrarInfo() {
		System.out.println("Nombre del titular: "+titular+ ", Cantidad del titular: "+cantidad);
	}
	
}
