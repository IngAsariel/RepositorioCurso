package com.mx.Perros;

import java.util.InputMismatchException;
import java.util.Scanner;


public class Principal {

	public static void main(String[] args) {
		//Instanciar para crear objetos
		Perro p1 = new Perro(12345, "Moli", "Shitzu", "Hembra", 6);
		Perro p2 = new Perro(23456, "Tatina", "Golden", "Hembra", 10);
		Perro p3 = new Perro(34567, "Bruno", "Rottweiler", "Macho", 11);
		Perro p4 = new Perro(45678, "Paquito", "Chihuahua", "Macho", 5);
		Perro p5 = new Perro(56789, "Samantha", "French Poodle", "Hembra", 18);
		
		//Instancia Implementacion
		Implementacion imp = new Implementacion();
		
		//Declaracion de Variable Aux
		Perro auxPerro = null;
		
		//Crear
		imp.create(p1);
		imp.create(p2);
		imp.create(p3);
		imp.create(p4);
		imp.create(p5);
		
//		//Leer
//		imp.read();
//		
//		//Buscar
//		System.out.println("-----------BUSCAR----------");
//		auxPerro = imp.find(0);
//		System.out.println("Perro encontrado: " + auxPerro);
//		
//		//Editar
//		System.out.println("-----------EDITAR----------");
//		auxPerro = imp.find(0);
//		auxPerro.setAnio(1);
//		imp.update(0, auxPerro);
//		System.out.println("Perro Editado\n " + auxPerro);
//		
//		//Eliminar 
//		System.out.println("------------ELIMINAR------------");
//		imp.delete(0);
//		System.out.println("Lista Actualizada\n " );
//		imp.read();
//		
//		//Contar
//		System.out.println("-----------CONTAR-----------");
//		imp.contar();
		
		//CREACION DEL MENU INTERACTIVO
		
		//Declaracion de variables
		Scanner scan = new Scanner(System.in);
		int menuP = 0, menuS = 0, indice = 0;
		String nombre, raza, genero;
		int id = 0, anio = 0;
		int auxId = 0;
		boolean bandera = false;
		
		do {
			System.out.println("---------------MENU--------------");
			System.out.println("1.Create");
			System.out.println("2.Read");
			System.out.println("3.Update");
			System.out.println("4.Delete");
			System.out.println("5.Find");
			System.out.println("6.Count");
			System.out.println("7.Exit");
			System.out.println("-----ELIGE UNA OPCION DENTRO DEL MENU-----");
			try {
				menuP = scan.nextInt();
				scan.nextLine();
				
				switch(menuP) {
				case 1:
					System.out.println("---------------CREATE--------------");
					System.out.println("Ingrese el Id del perro");
					id = scan.nextInt();
					scan.nextLine();
					
					System.out.println("Ingrese el nombre del perro");
					nombre = scan.nextLine();
					
					System.out.println("Ingrese la raza del perro");
					raza = scan.nextLine();
					
					System.out.println("Ingrese el genero del perro");
					genero = scan.nextLine();
					
					System.out.println("Ingrese la edad del perro");
					anio = scan.nextInt();
					
					auxPerro = new Perro(id, nombre, raza, genero, anio);
					bandera = false;
					for (Perro p : imp.listPerro) {
					    if (id == p.getId()) {
					        bandera = true;
					        break;
					    }
					}
					
					if (bandera == true) {
					    System.out.println("El perro que desea agregar ya existe");
					} else {
					    imp.create(auxPerro);
					    System.out.println("Su perro ha sido agregado correctamente");
					}
					break;
				case 2:
					System.out.println("----------------READ---------------");
					imp.read();
					break;
				case 3:
					System.out.println("--------------UPDATE-------------");
					imprimirDatos(imp);
					if(imp.listPerro.size() > 0) {
						System.out.println("Ingrese el indice a editar");
						indice = scan.nextInt();
						scan.nextLine();
						
						if(indice >= 0 && indice < imp.listPerro.size()) {
							auxPerro = imp.find(indice);
							do {
								System.out.println("-----------MENU EDIT-------------");
								System.out.println("1.Id");
								System.out.println("2.Nombre");
								System.out.println("3.Raza");
								System.out.println("4.Genero");
								System.out.println("5.Edad");
								System.out.println("6.Exit");
								System.out.println("Ingrese una opcion del menu");
								menuS = scan.nextInt();
								scan.nextLine();
								switch(menuS) {
								case 1:
									System.out.println("Ingrese el Id del perro  a editar");
									id = scan.nextInt();
									scan.nextLine();
									bandera = false;
									for(Perro p:imp.listPerro) {
										if(id == p.getId()) {
											bandera = true;
											break;
										}
									}
									
									if(bandera == true) {
										System.out.println("El id que quiere usar ya existe");
									}else {
										System.out.println("El Id se modifico correctamente");
										auxPerro.setId(id);
									}
									break;
								case 2:
									System.out.println("Ingrese el nombre del perro a editar");
									nombre = scan.nextLine();
									auxPerro.setNombre(nombre);
									System.out.println("El nombre se modifico correctamente");
									break;
								case 3:
									System.out.println("Ingrese la raza del perro a editar");
									raza = scan.nextLine();
									auxPerro.setRaza(raza);
									System.out.println("La raza se modifico correctamente");
									break;
								case 4:
									System.out.println("Ingrese el genero del perro a editar");
									genero = scan.nextLine();
									auxPerro.setGenero(genero);
									System.out.println("El genero se modifico correctamente");
									break;
								case 5:
									System.out.println("Ingrese la edad del perro a editar");
									anio = scan.nextInt();
									auxPerro.setAnio(anio);
									System.out.println("La edad se modifico correctamente");
									break;
								case 6:
									System.out.println("Regresando al menu principal");
									break;
									default:
										System.out.println("Dato invalido, seleccione una opcion del 1 al 6");
										break;
								   }
								}while(menuS != 6);
						}else {
							System.out.println("El indice que agrego no cumple con las especificaciones");
						}
					}
					break;
				case 4:
					System.out.println("-----------------DELETE-------------------");
					System.out.println("Ingrese el Id del perro a eliminar");
					auxId = scan.nextInt();
					scan.nextLine();
					
					auxPerro = null;
					bandera = false;
					
					for(Perro p:imp.listPerro) {
						if(auxId == p.getId()) {
							bandera = true;
							auxPerro = p;
							break;
						}
					}
					
					if(bandera == true) {
						System.out.println("Se ha eliminado el Perro: " + auxPerro);
						imp.listPerro.remove(auxPerro);
					}else {
						System.out.println("El perro que desea eliminar no existe");
					}
					break;
				case 5:
					System.out.println("-----------------FIND-------------------");
					System.out.println("Ingrese el Id del perro a buscar");
					auxId = scan.nextInt();
					scan.nextLine();
					
					auxPerro = null;
					bandera = false;
					
					for(Perro p:imp.listPerro) {
						if(auxId == p.getId()) {
							bandera = true;
							auxPerro = p;
							break;
						}
					}
					
					if(bandera == true) {
						System.out.println("Se ha encontrado el Perro: " + auxPerro);
					}else {
						System.out.println("El perro que deseas buscar no existe");
					}
					break;
				case 6:
					System.out.println("--------------COUNT-------------");
					imp.contar();
					break;
				case 7:
					System.out.println("Saliendo del programa !Regrese Pronto!");
					break;
					default:
						System.out.println("Error de dato, ingrese un valor entre el 1 y 7");
						break;
				}
			}catch(InputMismatchException e) {
				System.out.println("Entrada invalida, por favor ingrese un numero");
				scan.nextLine();
			}
		}while(menuP != 7);
		

	}
	private static void imprimirDatos(Implementacion imp) {
		System.out.println("----------Perros Registradas------------");
		if(imp.listPerro.size() > 0) {
			for(int i = 0; i < imp.listPerro.size(); i++) {
				System.out.println("El perro ["+i+"] con el id: "+imp.listPerro.get(i).getId()+" y con nombre "+imp.listPerro.get(i).getNombre());
			}
		}else {
			System.out.println("No existen perros registradas");
		}
		
	}
	
}
