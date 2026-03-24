package com.mx.Empleados;

public class Main {

	public static void main(String[] args) {
		//Instanciar EmpleadoTiempoCompleto
		EmpleadoTiempoCompleto ET = new EmpleadoTiempoCompleto("Venid", 24, 3500);
		System.out.println(ET);
		ET.calclularBono();
		
		//Instamciar EmpleadoPorHora
		EmpleadoPorHoras EH = new EmpleadoPorHoras("Asariel", 35, 4700);
		EmpleadoPorHoras EH1 = new EmpleadoPorHoras("Ochoa", 20, 2300);
		System.out.println(EH);
		EH.calclularBono();
		
		System.out.println(EH1);
		EH1.calclularBono();
	}
}
