package com.mx.Empleados;

public abstract class Empleado {
	
	//Declaracion de atributos
	protected String nombre;
	protected int edad;
	protected double salario;
	
	//Metodo abstracto
	public abstract void calclularBono();
	
	//Constructor Vacio
	public Empleado(){}

	//Declaracion Parametrizado
	public Empleado(String nombre, int edad, double salario) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.salario = salario;
	}

	//Declaracion de gettes and setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}

	//Declaracion de toString
	@Override
	public String toString() {
		return "Empleado [nombre=" + nombre + ", edad=" + edad + ", salario=" + salario + "]";
	};

}
