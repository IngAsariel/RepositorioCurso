package com.mx.Perros;

import java.util.ArrayList;
import java.util.List;

public class Implementacion implements IMetodos{
	
	//Declaracion de Lista
	List<Perro> listPerro = new ArrayList<Perro>();
	
	@Override
	public void create(Perro perro) {
		listPerro.add(perro);
		
	}

	@Override
	public void read() {
		System.out.println(listPerro);
		
	}

	@Override
	public void update(int indice, Perro perro) {
		listPerro.set(indice, perro);
		
	}

	@Override
	public void delete(int indice) {
		listPerro.remove(indice);
		
	}

	@Override
	public Perro find(int indice) {
		
		return listPerro.get(indice);
	}
	
	public void contar() {
		System.out.println("En la lista hay " + listPerro.size() + " perros");
	}

}
