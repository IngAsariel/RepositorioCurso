package com.mx.Cuentas;

public class Main {

	public static void main(String[] args) {
		
		//Instanciar Cuenta Ahorro
		CuentaAhorro c = new CuentaAhorro("Asariel", 35000, 20);
		CuentaAhorro c1 = new CuentaAhorro("Janet", -1200.50, 15);
		
		c.mostrarInfo();
		c.calcularInteres();
		
		c1.mostrarInfo();
		c1.calcularInteres();
	}

}
