package com.mx.Deportes;

public abstract class Deporte {

	//Declaracion de parametros
	protected String nombre;
	protected int nJugadores;
	protected int duracion;
	
	//Metodo concreto
	public void juego(String equipo, String pais) {
		System.out.println("El equipo: "+equipo+" juega en: "+pais);
	}
	
	//Metodo abstracto
	public abstract void proteccion();
	
	//Constructor vacio
	public Deporte() {}

	//Constructor Parametrizado
	public Deporte(String nombre, int nJugadores, int duracion) {
		super();
		this.nombre = nombre;
		this.nJugadores = nJugadores;
		this.duracion = duracion;
	}

	//Declaracion de getters and setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getnJugadores() {
		return nJugadores;
	}

	public void setnJugadores(int nJugadores) {
		this.nJugadores = nJugadores;
	}

	public int getDuracion() {
		return duracion;
	}

	public void setDuracion(int duracion) {
		this.duracion = duracion;
	}

	//Declaracion de toString
	@Override
	public String toString() {
		return "Deporte [nombre=" + nombre + ", nJugadores=" + nJugadores + ", duracion=" + duracion
				+ "]\n";
	}
	
}
