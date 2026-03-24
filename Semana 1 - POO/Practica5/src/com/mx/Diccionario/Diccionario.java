package com.mx.Diccionario;

public class Diccionario {

	//Declaracion de Atributos
	private String word;
	private String palabra;
	
	//Declaracion de Constructores
	//Constructor Vacio
	public Diccionario() {}

	//Constructor parametrizado
	public Diccionario(String word, String palabra) {
		super();
		this.word = word;
		this.palabra = palabra;
	}

	//Sobrecarga constructor
	public Diccionario(String word) {
		this.word = word;
	}
	
	//Declaracion de Getters and Setters
	public String getWord() {
		return word;
	}

	public void setWord(String word) {
		this.word = word;
	}

	public String getPalabra() {
		return palabra;
	}

	public void setPalabra(String palabra) {
		this.palabra = palabra;
	}

	//Declaracion de toString
	@Override
	public String toString() {
		return "Diccionario [word=" + word + ", palabra=" + palabra + "]\n";
	}
	
	
}
