package com.mx.Autos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Auto auto1 = new Auto("0868BJB", "Ford", "Mustang", 1968, "Rojo", 580000.00);
		Auto auto2 = new Auto("C4636GJD", "Nissan", "Tzuru", 2004, "Blanco", 57000.00);
		Auto auto3 = new Auto("R0811GBH", "Honda", "Civic", 2005, "Gris", 70000.00);
		Auto auto4 = new Auto("E0425FKC", "Volkswagen", "Jetta", 2010, "Arena", 120000.00);
		Auto auto5 = new Auto("T1321KNN", "Dodge", "Ram", 2020, "Negro", 420000.00);
		
		List<Auto> listAuto = new ArrayList<Auto>();
		
		//Agregar
		listAuto.add(auto1);
		listAuto.add(auto2);
		listAuto.add(auto3);
		listAuto.add(auto4);
		listAuto.add(auto5);
//		
//		System.out.println(listAuto);
		Auto auxAuto = null;
//		
//		//Busqueda
//		System.out.println("\nBUSQUEDA");
//		auxAuto = listAuto.get(4);
//		System.out.println("Auto encontrado: " + auxAuto);
//		
//		//Editar
//		System.out.println("\nEDITAR");
//		auxAuto = listAuto.get(1);
//		auxAuto.setAnio(2000);
//		auxAuto.setColor("VerdeAzul");
//		System.out.println("Auto editado: " + auxAuto);
//		
//		//Eliminar
//		System.out.println("\nELIMINAR");
//		listAuto.remove(0);
//		System.out.println("Lista Actualizada: " + listAuto);
//		
//		//Limpiar Lista
//		listAuto.clear();
//		
//		//Validacion de Lista Vacia
//		if(listAuto.isEmpty()) {
//			System.out.println("\nLa lista no contiene datos");
//		}else {
//			System.out.println("\nLa lista contiene datos: " + listAuto);
//		}
		Scanner scan = null; 
		int menuPrincipal = 0, menuSecundario = 0, indice = 0;
		String auxMatricula;
		
		String matricula, marca, modelo, color;
		int anio;
		double precio;
		boolean bandera = false;
		
		do {
			System.out.println("---------MENU PRINCIPAL---------");
			System.out.println("1.Agregar");
			System.out.println("2.Mostrar");
			System.out.println("3.Editar");
			System.out.println("4.Buscar");
			System.out.println("5.Eliminar");
			System.out.println("6.Contar");
			System.out.println("7.Limpiar");
			System.out.println("8.Salir");
			scan = new Scanner(System.in);
			menuPrincipal = scan.nextInt();
			
			switch(menuPrincipal) {
			case 1:
				System.out.println("--------1.AGREGAR---------");
				System.out.println("Ingrese la Matreicula del Auto");
				scan = new Scanner(System.in);
				matricula = scan.nextLine();
				
				System.out.println("Ingrese la Marca del Auto");
				scan = new Scanner(System.in);
				marca = scan.nextLine();
				
				System.out.println("Ingrese el Modelo del Auto");
				scan = new Scanner(System.in);
				modelo = scan.nextLine();
				
				System.out.println("Ingrese el anio del Auto");
				scan = new Scanner(System.in);
				anio = scan.nextInt();
				
				System.out.println("Ingrese el Color del Auto");
				scan = new Scanner(System.in);
				color = scan.nextLine();
				
				System.out.println("Ingrese el Precio del Auto");
				scan = new Scanner(System.in);
				precio = scan.nextDouble();
				
				auxAuto = new Auto(matricula, marca, modelo, anio, color, precio);
				
				for (Auto a : listAuto) {
				    if (matricula.equalsIgnoreCase(a.getMatricula())) {
				        bandera = true;
				        break;
				    }
				}

				if (bandera == true) {
				    System.out.println("No se Puede Agregar tu Automovil Porque ya Existe");
				} else {
				    listAuto.add(auxAuto);
				    System.out.println("Se ha Agregado Correctamente su Auto");
				}
				break;
			case 2:
				System.out.println("--------2.MOSTRAR---------");
				if(listAuto.isEmpty()) {
					System.out.println("La Lista No Cuenta con Datos en Este Momento");
				}
				System.out.println(listAuto);
				break;
			case 3:
				System.out.println("--------3.EDITAR---------");
				System.out.println("Ingrese el Indice del Automovil a Editar");
				scan = new Scanner(System.in);
				indice = scan.nextInt();
				
				if (indice >= 0 && indice < listAuto.size()) {
				    auxAuto = listAuto.get(indice);
				    System.out.println("Auto seleccionado: " + auxAuto);
				    
				    do {
				    	System.out.println("---------MENU EDITAR---------");
						System.out.println("1.Matricula");
						System.out.println("2.Marca");
						System.out.println("3.Modelo");
						System.out.println("4.Anio");
						System.out.println("5.Color");
						System.out.println("6.Precio");
						System.out.println("7.Salir");
						scan = new Scanner(System.in);
						menuSecundario = scan.nextInt();
						
						switch(menuSecundario) {
						case 1:
							System.out.println("Ingrese la Nueva Matricula");
							scan = new Scanner(System.in);
							matricula = scan.nextLine();
							auxAuto.setMatricula(matricula);
							System.out.println("La Operacion se Realizo Correctamente");
							break;
						case 2:
							System.out.println("Ingrese la Nueva Marca");
							scan = new Scanner(System.in);
							marca = scan.nextLine();
							auxAuto.setMarca(marca);
							System.out.println("La Operacion se Realizo Correctamente");
							break;
						case 3:
							System.out.println("Ingrese el Nuevo Modelo");
							scan = new Scanner(System.in);
							modelo = scan.nextLine();
							auxAuto.setModelo(modelo);
							System.out.println("La Operacion se Realizo Correctamente");
							break;
						case 4:
							System.out.println("Ingrese el Nuevo Anio");
							scan = new Scanner(System.in);
							anio = scan.nextInt();
							auxAuto.setAnio(anio);
							System.out.println("La Operacion se Realizo Correctamente");
							break;
						case 5:
							System.out.println("Ingrese el Nuevo Color");
							scan = new Scanner(System.in);
							color = scan.nextLine();
							auxAuto.setColor(color);
							System.out.println("La Operacion se Realizo Correctamente");
							break;
						case 6:
							System.out.println("Ingrese el Nuevo Precio");
							scan = new Scanner(System.in);
							precio = scan.nextDouble();
							auxAuto.setPrecio(precio);
							System.out.println("La Operacion se Realizo Correctamente");
							break;
						case 7:
							System.out.println("Regresando al Menu Principal");
							break;
						default:
							System.out.println("Error: Ingrese Una Opcion del 1 al 7");
							break;
						}
				    }while(menuSecundario != 7);
				    
				} else {
				    System.out.println("El índice ingresado no existe en la lista.");
				}
				break;
			case 4:
				System.out.println("--------4.BUSCAR---------");
				System.out.println("Ingrese la Matricula del Automovil");
				scan = new Scanner(System.in);
				auxMatricula = scan.nextLine();
				
				bandera = false; //Se debe de reiniciar e nuestras variables bandera y auxAuto
				auxAuto = null;
				
				for(Auto a:listAuto) {
					if(auxMatricula.equalsIgnoreCase(a.getMatricula())) {
						bandera = true;
						auxAuto = a;//Guardamos en nuestra variable auxiliar nuestro dato encontrado
						break;
					}
				}
				if(bandera == true) {
					System.out.println("Automovil Encontrado: " + auxAuto);
				}else {
					System.out.println("El Automovil que Desea Buscar No Existe");
				}
				break;
			case 5:
				System.out.println("--------5.ELIMINAR---------");
				System.out.println("Ingrese la Matricula del Automovil a Eliminar");
				scan = new Scanner(System.in);
				auxMatricula = scan.nextLine();
				
				bandera = false; //Se debe de reiniciar e nuestras variables bandera y auxAuto
				auxAuto = null;
				
				for(Auto a:listAuto) {
					if(auxMatricula.equalsIgnoreCase(a.getMatricula())) {
						bandera = true;
						auxAuto = a;//Guardamos en nuestra variable auxiliar nuestro dato encontrado
						break;
					}
				}
				if(bandera == true) {
					System.out.println("Se ha Eliminado el Automovil: " + auxAuto);
					listAuto.remove(auxAuto);
				}else {
					System.out.println("El Automovil que Desea Eliminar No Existe");
				}
				break;
			case 6:
				System.out.println("--------6.CONTAR---------");
				System.out.println("Existen " + listAuto.size() +  " Automoviles Registrados");
				break;
			case 7:
				System.out.println("--------6.LIMPIAR---------");
				listAuto.clear();
				System.out.println("La Tabla ha Sido Limpiada");
				break;
			case 8:
				System.out.println("Saliendo de la Aplicacion !Vuelva Pronto!");
				break;
			}
		}while(menuPrincipal != 8);
	}

}
