package com.mx.Cuentas;

public class CuentaAhorro extends Cuenta{
	
	//Declaracion de atributos
	private double tasaInteres;
	
	//Constructor Vacio
	public CuentaAhorro() {}

	public CuentaAhorro(String titular, double cantidad, double tasaInteres) {
		super(titular, cantidad);
		this.tasaInteres = tasaInteres;
	}

	public double getTasaInteres() {
		return tasaInteres;
	}

	public void setTasaInteres(double tasaInteres) {
		this.tasaInteres = tasaInteres;
	}

	@Override
	public String toString() {
		return "CuentaAhorro [titular=" + titular + ", cantidad=" + cantidad + ", tasaInteres=" + tasaInteres + "]";
	}

	//Metodo Personalizado
	public void calcularInteres() {
		double interes = cantidad*tasaInteres/100;
		System.out.println("Interes Generado: " +interes);
	}
	
}
