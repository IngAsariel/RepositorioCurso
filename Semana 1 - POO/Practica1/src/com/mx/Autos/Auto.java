package com.mx.Autos;

public class Auto {
	private String matricula;
	private String marca;
	private String modelo;
	private int anio;
	private String color;
	private double precio;
	
	public Auto() {
		
	}
	
	public Auto(String matricula, String marca, String modelo, int anio, String color, double precio) {
		this.matricula = matricula;
		this.marca = marca;
		this.modelo = modelo;
		this.anio = anio;
		this.color = color;
		this.precio = precio;
	}
	
	public String getMarca() {
		return this.marca;
	}
	
	public void setMarca(String newMarca) {
		this.marca = newMarca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String newModelo) {
		this.modelo = newModelo;
	}

	public int getAnio() {
		return anio;
	}

	public void setAnio(int newAnio) {
		this.anio = newAnio;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String newColor) {
		this.color = newColor;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double newPrecio) {
		this.precio = newPrecio;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String newMatricula) {
		this.matricula = newMatricula;
	}

	@Override
	public String toString() {
		return "Auto [matricula=" + matricula + ", marca=" + marca + ", modelo=" + modelo + ", anio=" + anio
				+ ", color=" + color + ", precio=" + precio + "]\n";
	}

	
	
}
