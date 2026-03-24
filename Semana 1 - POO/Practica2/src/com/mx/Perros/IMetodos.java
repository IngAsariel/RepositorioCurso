package com.mx.Perros;

public interface IMetodos {
	
	public void create(Perro perro);
	
	public void read();
	
	public void update(int indice, Perro perro);
	
	public void delete(int indice);
	
	public Perro find(int indice);
}
