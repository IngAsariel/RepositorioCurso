package com.mx.Diccionario;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		//Instanciar Objetos
		Diccionario dic1 = new Diccionario("Cat", "Gato");
		Diccionario dic2 = new Diccionario("Dog", "Perro");
		Diccionario dic3 = new Diccionario("Car", "Carro");
		
		//Instanciar Implementacion
		Implementacion imp = new Implementacion();
		
		//Variable Auxiliar
		Diccionario auxD = null;
		
		//Crear
		imp.create(dic1);
		imp.create(dic2);
		imp.create(dic3);
		
//		//Leer
//		imp.read();
		
		//Variables extras
		int menuP = 0, menuS = 0;
		String word, palabra;
		Scanner scan = new Scanner(System.in);
		
		do {
		System.out.println("-----------------MENU----------------");
		System.out.println("1.Agregar nueva palabra");
		System.out.println("2.Buscar Palabra");
		System.out.println("3.Mostrar Palabras");
		System.out.println("4.Salir");
		try {
			menuP = scan.nextInt();
			scan.nextLine();
			switch(menuP){
			case 1:
                System.out.println("-------------AGREGAR--------------");
                System.out.print("Ingrese la palabra en Inglés: ");
                word = scan.nextLine();

                if (imp.find(new Diccionario(word)) != null) {
                    System.out.println("La palabra ya existe en el diccionario.");
                } else {
                    System.out.print("Ingrese la palabra en Español: ");
                    palabra = scan.nextLine();
                    auxD = new Diccionario(word, palabra);
                    imp.create(auxD);
                    System.out.println("Palabra agregada correctamente.");
                }
                break;
			case 2:
				System.out.println("-------------BUSCAR--------------");
                System.out.print("Ingrese la palabra en Inglés: ");
                word = scan.nextLine();
                auxD = imp.find(new Diccionario(word));
                if (auxD != null) {
                    System.out.println("Traducción: " + auxD.getPalabra());
                } else {
                    System.out.println("La palabra no existe en el diccionario.");
                }
                break;
			case 3:
				System.out.println("-------------MOSTRAR--------------");
                imp.read();
				break;
			case 4:
				System.out.println("Saliendo del programa !Vuelva Pronto!");
					break;
                default:
                	System.out.println("Error de dato, selecciona una opcion entre el 1 y 4");
                break;
			}
		}catch(InputMismatchException e) {
			System.out.println("Entrada invalida, por favor ingrese un numero");
			scan.nextLine();
		}
	  }while(menuP != 4);
	}

}
