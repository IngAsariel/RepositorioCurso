package com.mx.ClaseAbstracta;

//Abstract entiende, como una clase abstracta y esta clase no se puede instanciar, solo heredar
public abstract class Profesionista {
	
	//Los parametros deben ir en protected ya que estamos usando una clase abstracta(tambien aplica para herencia el protected)
	protected String nombre;
	protected String apellido;
	protected int edad;
	protected int cedula;
	protected String universidad;
	protected int experencia;
	
	//Metodo concreto
	public void cobrar(String trabajo, double sueldo) {
		System.out.println("Trabajo como: "+ trabajo + " y me pagan: " + sueldo);
	}
	
	//Metodo abstracto
	public abstract void trabajar();
	
	//Constructor vacio
	public Profesionista() {}

	//Constructor parametrizado
	public Profesionista(String nombre, String apellido, int edad, int cedula, String universidad, int experencia) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		this.cedula = cedula;
		this.universidad = universidad;
		this.experencia = experencia;
	}

	//Declaracion de getters and setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public int getCedula() {
		return cedula;
	}

	public void setCedula(int cedula) {
		this.cedula = cedula;
	}

	public String getUniversidad() {
		return universidad;
	}

	public void setUniversidad(String universidad) {
		this.universidad = universidad;
	}

	public int getExperencia() {
		return experencia;
	}

	public void setExperencia(int experencia) {
		this.experencia = experencia;
	}

	//Declaracion del toString
	@Override
	public String toString() {
		return "Profesionista [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", cedula=" + cedula
				+ ", universidad=" + universidad + ", experencia=" + experencia + "]\n";
	};
	
}
