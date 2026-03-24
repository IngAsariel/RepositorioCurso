package com.mx.Diccionario;

import java.util.HashMap;

public class Implementacion implements IMetodos{
	 //Declaracion del HashMap
	HashMap<String, Diccionario> hash = new HashMap<String, Diccionario>();
	
	@Override
	public void create(Diccionario diccionario) {
		hash.put(diccionario.getWord(), diccionario);
		
	}

	@Override
	public void read() {
		System.out.println(hash);
		
	}

	@Override
	public void update(Diccionario diccionario) {
		hash.put(diccionario.getWord(), diccionario);
		
	}

	@Override
	public void delete(Diccionario diccionario) {
		hash.remove(diccionario.getWord(), diccionario);
		
	}

	@Override
	public Diccionario find(Diccionario diccionario) {

		return hash.get(diccionario.getWord());
	}

	//Declaracion de Metodo personalizado
	public void contar() {
		System.out.println("Existen " + hash.size() + " en el HashMap");
	}
}
