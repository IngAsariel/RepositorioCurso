package com.mx.Empleados;

public class EmpleadoTiempoCompleto extends Empleado{

	@Override
	public void calclularBono() {
		System.out.println("Bono calculado: $" + (salario*.20) + "\n");
		
	}
	
	//Constructor vacio
	public EmpleadoTiempoCompleto() {}

	
	public EmpleadoTiempoCompleto(String nombre, int edad, double salario) {
		super(nombre, edad, salario);
	}

	@Override
	public String toString() {
		return "EmpleadoTiempoCompleto [nombre=" + nombre + ", edad=" + edad + ", salario=" + salario + "]\n";
	}

}
