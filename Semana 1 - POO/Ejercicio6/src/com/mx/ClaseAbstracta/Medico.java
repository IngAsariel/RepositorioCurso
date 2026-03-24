package com.mx.ClaseAbstracta;

public class Medico extends Profesionista{

	//Ocupamos el private porque ya no estamos creando una clase abstracta
	private String especialidad;
	private String consultorio;
	private double costoConsulta;
	
	@Override
	public void trabajar() {
		System.out.println("Trabajo en turnos nocturnos");
		
	}
	
	//Constructor vacio
	public Medico() {}

	//Constructor parametrizado con herencia 
	public Medico(String nombre, String apellido, int edad, int cedula, String universidad, int experencia,
			String especialidad, String consultorio, double costoConsulta) {
		super(nombre, apellido, edad, cedula, universidad, experencia);
		this.especialidad = especialidad;
		this.consultorio = consultorio;
		this.costoConsulta = costoConsulta;
	}

	//Declaracion getters and setters
	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	public String getConsultorio() {
		return consultorio;
	}

	public void setConsultorio(String consultorio) {
		this.consultorio = consultorio;
	}

	public double getCostoConsulta() {
		return costoConsulta;
	}

	public void setCostoConsulta(double costoConsulta) {
		this.costoConsulta = costoConsulta;
	}

	//Declaracion del toString con herencia 
	@Override
	public String toString() {
		return "Medico [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", cedula=" + cedula
				+ ", universidad=" + universidad + ", experencia=" + experencia + ", especialidad=" + especialidad
				+ ", consultorio=" + consultorio + ", costoConsulta=" + costoConsulta + "]";
	}

}
