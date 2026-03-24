package com.mx.Deportes;

public class Principal {

	public static void main(String[] args) {
		
		//Instanciar Football
		Football f1 = new Football("America", 11, 90, "Colectivo", "Cancha", "Mexico");
		System.out.println(f1);
		f1.proteccion();
		f1.juego(f1.getNombre(), f1.getnPaises());
		
		//Instanciar Americano
		Americano a1 = new Americano("Pitsburg", 56, 210, "Colectivo", "Campo", "EUE");
		System.out.println(a1);
		a1.proteccion();
		a1.juego(a1.getNombre(), a1.getOrigen());

	}

}
