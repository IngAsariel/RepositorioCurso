package com.mx.ClaseAbstracta;

public class Abogado extends Profesionista{

	//Declaracion de parametros
	private String tipo;
	private String despacho;
	private double honorarios;
	
	//Implementacion metodo generado por la clase abstracta
	@Override
	public void trabajar() {
		System.out.println("Trabajo de 9m a 5pm");
	}

	//Constructor vacio
	public Abogado() {}

	//Constructor Parametrizado con herencia
	public Abogado(String nombre, String apellido, int edad, int cedula, String universidad, int experencia,
			String tipo, String despacho, double honorarios) {
		super(nombre, apellido, edad, cedula, universidad, experencia);
		this.tipo = tipo;
		this.despacho = despacho;
		this.honorarios = honorarios;
	}

	//Declaracion de getters and setters
	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getDespacho() {
		return despacho;
	}

	public void setDespacho(String despacho) {
		this.despacho = despacho;
	}

	public double getHonorarios() {
		return honorarios;
	}

	public void setHonorarios(double honorarios) {
		this.honorarios = honorarios;
	}

	//Declaracion de toString con herencia
	@Override
	public String toString() {
		return "Abogado [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", cedula=" + cedula
				+ ", universidad=" + universidad + ", experencia=" + experencia + ", tipo=" + tipo + ", despacho="
				+ despacho + ", honorarios=" + honorarios + "]";
	}
	
	
}
