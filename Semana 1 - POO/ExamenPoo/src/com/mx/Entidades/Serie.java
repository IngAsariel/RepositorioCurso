package com.mx.Entidades;

import Metodos.Entregable;

public class Serie implements Entregable{
	//Declaracion de atributos
     public String titulo;
     public int numeroTemporadas = 3;
     public boolean entregado = false;
     public String genero;
     public String creador;
     public Serie mayor = this;//Guardar la referencia del objeto actual
     
     //Declaracion de constructores
     //Constructor Vacio
     public Serie() {}
     
     public Serie(String titulo, String creador) {
    	 this.titulo = titulo;
    	 this.creador = creador;
     }
     
     public Serie(String titulo, int numeroTemporadas, String genero, String creador) {
    	 this.titulo = titulo;
    	 this.numeroTemporadas = numeroTemporadas;
    	 this.genero = genero;
    	 this.creador = creador;
     }

     //Declaracion de getters and setters
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getNumeroTemporadas() {
		return numeroTemporadas;
	}

	public void setNumeroTemporadas(int numeroTemporadas) {
		this.numeroTemporadas = numeroTemporadas;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getCreador() {
		return creador;
	}

	public void setCreador(String creador) {
		this.creador = creador;
	}

	//Sobreescritura del objeto serie
	@Override 
	public String toString() { 
		return "Serie [titulo=" + titulo + ", numeroTemporadas=" + numeroTemporadas + ", erntregado="+ entregado +", genero=" + genero
				+ ", creador=" + creador + "]\n";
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
		// TODO Auto-generated method stub
		return entregado;
	}
	
	//Uso del Metodo implementado
	@Override
	public void compareTo(Object a) {
		Serie[]listaSeries = (Serie[])a;
		for(int j=0; j < listaSeries.length; j++) {
			if(listaSeries[j].getNumeroTemporadas() > mayor.getNumeroTemporadas()) {
				mayor = listaSeries[j];
			}
		}
		System.out.println(mayor);
		
	}
     
     
}

