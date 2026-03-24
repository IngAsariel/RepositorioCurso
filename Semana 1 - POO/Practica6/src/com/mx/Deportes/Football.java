package com.mx.Deportes;

public class Football extends Deporte{

	//Declaracion de parametrso
	private String tipo;
	private String lugar;
	private String nPaises;
	
	@Override
	public void proteccion() {
		System.out.println("Es un deporte que no ocupa proteccion");
		
	}
	
	//Constructor vacio
	public Football() {}

	//Constructor parametrizado con herencia
	public Football(String nombre, int nJugadores, int duracion, String tipo, String lugar, String nPaises) {
		super(nombre, nJugadores, duracion);
		this.tipo = tipo;
		this.lugar = lugar;
		this.nPaises = nPaises;
	}

	//Declaracion de getters and setters
	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getLugar() {
		return lugar;
	}

	public void setLugar(String lugar) {
		this.lugar = lugar;
	}

	public String getnPaises() {
		return nPaises;
	}

	public void setnPaises(String nPaises) {
		this.nPaises = nPaises;
	}

	//Declaracion de toString con herencia
	@Override
	public String toString() {
		return "\nFootball [nombre=" + nombre + ", nJugadores=" + nJugadores + ", duracion=" + duracion + ", tipo=" + tipo
				+ ", lugar=" + lugar + ", nPaises=" + nPaises + "]\n";
	};
	
	
}
