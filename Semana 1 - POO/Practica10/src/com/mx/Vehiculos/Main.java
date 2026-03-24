package com.mx.Vehiculos;

import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		//Declaracion de lista
		List<Vehiculo> list = new ArrayList<Vehiculo>();
		
		//Instancia de auto
		Auto auto = new Auto("Ford", "Mustang Gt", 2010, 200.00, "Gasolina");
//		System.out.println(auto);
//		auto.calcularConsumo(100);
		
		//Instancia de motocicleta
		Motocicleta moto = new Motocicleta("Kawasaki", "z900", 2015, 180.00, 200);
//		System.out.println(moto);
//		moto.calcularConsumo(100);
		
		//Instancia de camion
		Camion camion = new Camion("Torton", "Freightliner", 2017, 150.00, 8);
//		System.out.println(camion);
//		camion.calcularConsumo(100);
		
		list.add(auto);
		list.add(moto);
		list.add(camion);
		
		System.out.println(list);
		
		for(Vehiculo v:list) {
			v.calcularConsumo(12);
		}
	}

}
