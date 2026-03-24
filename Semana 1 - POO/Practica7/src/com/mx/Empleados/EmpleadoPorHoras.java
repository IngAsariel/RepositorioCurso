package com.mx.Empleados;

public class EmpleadoPorHoras extends Empleado{

	@Override
	public void calclularBono() {
		if(edad > 25) {
			System.out.println("Bono calculado: $" + ((edad - 25)*100) + "\n");
		}else {
			System.out.println("No cuenta con bono ya que no tine mas de 25 anios de edad\n");
		}
		
	}

	public EmpleadoPorHoras() {}

	public EmpleadoPorHoras(String nombre, int edad, double salario) {
		super(nombre, edad, salario);
	}

	@Override
	public String toString() {
		return "EmpleadoPorHoras [nombre=" + nombre + ", edad=" + edad + ", salario=" + salario + "]\n";
	}
	
}
