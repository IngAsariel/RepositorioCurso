package com.mx.Entidades;

import Metodos.Entregable;

public class Videojuego implements Entregable{
	
	//Declaracion de atributos
	public String titulo;
	public int horasEstimadas = 10;
	public boolean entregado = false;
	public String genero;
	public String compañia;
	public Videojuego mayor = this;
	
	//Declaracion de constructores
	//Constructor vacio
	public Videojuego() {}
	
	//Constructores parametrizados
	public Videojuego(String titulo, int horasEstimadas) {
		this.titulo = titulo;
		this.horasEstimadas = horasEstimadas;
	}
	
	public Videojuego(String titulo, int horasEstimadas, String genero, String compañia) {
		this.titulo = titulo;
		this.horasEstimadas = horasEstimadas;
		this.genero = genero;
		this.compañia = compañia;
		}
	
	//Declaracion de getters and setters
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getHorasEstimadas() {
		return horasEstimadas;
	}

	public void setHorasEstimadas(int horasEstimadas) {
		this.horasEstimadas = horasEstimadas;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getCompañia() {
		return compañia;
	}

	public void setCompañia(String compañia) {
		this.compañia = compañia;
	}

	//Declaracion de ToString
	@Override
	public String toString() {
		return "Videojuego [titulo=" + titulo + ", horasEstimadas=" + horasEstimadas + ", entregado=" + entregado
				+ ", genero=" + genero + ", compañia=" + compañia + "]\n";
	}
	
	@Override
	public void entregar() {
		this.entregado = true;
	}

	@Override
	public void devolver() {
		this.entregado = false;
	}

	@Override
	public boolean isEntregado() {

		return entregado;
	}

	@Override
	public void compareTo(Object a) {
		Videojuego[]listaVideojuegos = (Videojuego[])a;
		for(int j=0; j < listaVideojuegos.length; j++) {
			if(listaVideojuegos[j].getHorasEstimadas() > mayor.getHorasEstimadas()) {
				mayor = listaVideojuegos[j];
			}
		}
		System.out.println(mayor);
		
	}
	
	
}

