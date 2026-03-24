package com.mx.Computadora;
//Para realizar la implementacion de una interface java se usa la palabra reservada implements seguido
//del nombre de la interface a implementar

import java.util.ArrayList;
import java.util.List;

public class Implementacion implements IMetodos{
	//Declaracion de una Lista, ya que vamos a generar datos en ella
	List<Computadora> listComputadora = new ArrayList<Computadora>();
	
	@Override //Esta anotacion indica que estamos realizando una sobreescritura de metodo, cambiando
	//el comportamiento inicial del metodo
	public void create(Computadora computadora) {
		listComputadora.add(computadora);
		
		
	}

	@Override
	public void read() {
		System.out.println(listComputadora);
		
	}

	@Override
	public void update(int indice, Computadora computadora) {
		listComputadora.set(indice, computadora);
		
	}

	@Override
	public void delete(int indice) {
		listComputadora.remove(indice);
		
	}

	@Override
	public Computadora find(int indice) {
		
		return listComputadora.get(indice);
	}
	
	//Metodo personalizado contar
	public void contar() {
		System.out.println("Existen " + listComputadora.size() + " computadoras en la lista");
	}
}
