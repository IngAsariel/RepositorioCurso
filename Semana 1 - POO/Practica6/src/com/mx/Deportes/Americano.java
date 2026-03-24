package com.mx.Deportes;

public class Americano extends Deporte{

	//Declaracion de atributos
	private String categoria;
	private String sitio;
	private String origen;
	
	@Override
	public void proteccion() {
		System.out.println("Es un deporte que si ocupa proteccion");
	}
	
	//Constructor vacio
	public Americano() {}

	//Constructor parametrizado con herencia
	public Americano(String nombre, int nJugadores, int duracion, String categoria, String sitio, String origen) {
		super(nombre, nJugadores, duracion);
		this.categoria = categoria;
		this.sitio = sitio;
		this.origen = origen;
	}

	//Declaracion de gettes and setters
	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public String getSitio() {
		return sitio;
	}

	public void setSitio(String sitio) {
		this.sitio = sitio;
	}

	public String getOrigen() {
		return origen;
	}

	public void setOrigen(String origen) {
		this.origen = origen;
	}

	//Declaracion de toString con herencia
	@Override
	public String toString() {
		return "\nAmericano [nombre=" + nombre + ", nJugadores=" + nJugadores + ", duracion=" + duracion + ", categoria="
				+ categoria + ", sitio=" + sitio + ", popularidad=" + origen + "]\n";
	}
	
}
