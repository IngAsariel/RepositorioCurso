package com.mx.Computadora;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {
	
	public static void main(String[] args) {
		//instanciar para crear los objetos
		Computadora compu1 = new Computadora("Dell", "Inspiron", 16, "Intel Core i7 8th Gen", 10000.20);
		Computadora compu2 = new Computadora("AlienWare", "Aurora 16", 32, "Intel Core i9 12th Gen ", 34000.50);
		Computadora compu3 = new Computadora("Lenovo", "Thinkpad", 32, "Ryzen7", 25000d);
		Computadora compu4 = new Computadora("Hp", "Pavilion", 12, "Intel core i3 ath", 18000.28);
		Computadora compu5 = new Computadora("Lenovo", "Ideapad", 16, "Ryzen 5",18765.30);
		
		//Instanciar implementacion para poder ocupar sus metodos declarados
		Implementacion imp = new Implementacion();
		
		//Objeto auxiliar
		Computadora auxC = null;
		
		//Crear
		imp.create(compu1);
		imp.create(compu2);
		imp.create(compu3);
		imp.create(compu4);
		imp.create(compu5);
		
//		//Leer
//		imp.read();
//		
//		//Buscar
//		System.out.println("-------------BUSCAR-------------");
//		auxC = imp.find(1);
//		System.out.println("Objeto encontrado\n " + auxC);
//		
//		//Editar
//		System.out.println("------------EDITAR------------");
//		auxC = imp.find(0);
//		auxC.setMarca("prueba");
//		imp.update(0, compu1);
//		System.out.println("Objeto Editado\n " + auxC);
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
		
		Scanner scan = new Scanner(System.in);
		int menuP = 0, menuS = 0, indice = 0;
		String marca, modelo, procesador;
		int ram;
		double precio;
		
		do {
			System.out.println("-------------MENU--------------");
			System.out.println("1.Create");
			System.out.println("2.Read");
			System.out.println("3.Update");
			System.out.println("4.Delete");
			System.out.println("5.Find");
			System.out.println("6.Count");
			System.out.println("7.Exit");
			System.out.println("-----ELIGE UNA OPCION DENTRO DEL MENU-----");
			//Declaracion del bloque TryCatch para evitar que el programa se detenga si el usuario
			//introduce valores no numericos
			try {
				menuP = scan.nextInt();//Espera que la accion o entrada del usuario sea entero
				scan.nextLine();//especificando que una vez reciba salte a la siguiente linea
				
				switch(menuP) {
				case 1:
					System.out.println("-----------CREATE----------");
					System.out.println("Ingresa los siguientes datos para registar la computadora");
					
					System.out.println("Marca:");
					marca = scan.nextLine();
					
					System.out.println("Modelo:");
					modelo = scan.nextLine();
					
					System.out.println("RAM:");
					ram = scan.nextInt();
					scan.nextLine();//Como nuestra siguiente linea no es de tipo int debemos limpiar nuevamente el buffer
					
					System.out.println("Procesador:");
					procesador = scan.nextLine();
					
					System.out.println("Precio:");
					precio = scan.nextDouble();
					scan.nextLine();
					
					//Instanciar con los valores recibidos el objeto
					auxC = new Computadora(marca, modelo, ram, procesador, precio);
					
					//Guardar
					imp.create(auxC);
					
					System.out.println("La computadora se ha agregado correctamente");
					break;
				case 2:
					System.out.println("------------READ------------");
					imp.read();
					break;
				case 3:
					System.out.println("--------------UPDATE--------------");
					imprimirDatos(imp);
					if(imp.listComputadora.size() > 0) {
						System.out.println("Elige el indice que desea editar");
						indice = scan.nextInt();
						scan.nextLine();
						
						System.out.println("Informacion completa del indice a editar\n "+auxC);
						
						if(indice >= 0 && indice < imp.listComputadora.size()) {
							auxC = imp.find(indice);
							do {
								System.out.println("----------MENU EDITAR--------");
								System.out.println("1.MARCA");
								System.out.println("2.MODELO");
								System.out.println("3.RAM");
								System.out.println("4.PROCESADOR");
								System.out.println("5.PRECIO");
								System.out.println("6.Exit");
								menuS = scan.nextInt();
								scan.nextLine();
								switch(menuS) {
								case 1:
									System.out.println("Ingrese la nueva marca");
									marca = scan.nextLine();
									auxC.setMarca(marca);
									break;
								case 2:
									System.out.println("Ingrese el nuevo modelo");
									modelo = scan.nextLine();
									auxC.setModelo(modelo);
									break;
								case 3:
									System.out.println("Ingrese la nueva ram");
									ram = scan.nextInt();
									auxC.setRam(ram);
									break;
								case 4:
									System.out.println("Ingrese el nuevo procesador");
									procesador = scan.nextLine();
									auxC.setProcesador(procesador);
									break;
								case 5:
									System.out.println("Ingrese el nuevo precio");
									precio = scan.nextDouble();
									auxC.setPrecio(precio);
									break;
								case 6:
									System.out.println("Regresando al menu principal");
									break;
								default:
									System.out.println("Valor fuera de rangor: Ingrese un valor del 1 al 6");
									break;
								}
							}while(menuS != 6);
						}else {
							System.out.println("El indice que indico no existe dentro de la lista");
						}
					}
					break;
				case 4:
					System.out.println("----------DELETE----------");
					imprimirDatos(imp);
					if(imp.listComputadora.size() > 0) {
						System.out.println("Indique el indice que desee eliminar");
						indice = scan.nextInt();
						scan.nextLine();
						if(indice >= 0 && indice < imp.listComputadora.size()) {
							imp.delete(indice);
							System.out.println("Se Elimino correctamente");
						}else {
							System.out.println("El indice que intenta eliminar no existe");
						}
					}
					
					break;
				case 5:
					System.out.println("----------------FIND---------------");
					imprimirDatos(imp);
					if(imp.listComputadora.size() > 0) {
						System.out.println("Indique el indice que desea buscar");
						indice = scan.nextInt();
						scan.nextLine();
						if(indice >= 0 && indice < imp.listComputadora.size()) {
							auxC = imp.find(indice);
							System.out.println("La computadora que busca es: \n"+auxC);
						}else {
							System.out.println("El indice que indico no existe");
						}
					}
					break;
				case 6:
					System.out.println("--------------COUNT-------------");
					imp.contar();
					break;
				case 7:
					System.out.println("Saliendo de la aplicacion !Vuevla Pronto!");
					break;
					default:
						System.out.println("Dato invalido, seleccione una opcion entre el 1 y el 7");
					break;
				}
			}catch(InputMismatchException e) {
				System.out.println("Entrada invalida, por favor ingrese un numero");
				scan.nextLine();
			}
		}while(menuP != 7);
	}
//Metodo estatico asociado a la clase, que es un metodo que puedo utilizar en cualquier parte de mi clase
//sin la necesidad de una instancia
	private static void imprimirDatos(Implementacion imp) {
		System.out.println("----------Computadoras Registradas------------");
		if(imp.listComputadora.size() > 0) {
			for(int i = 0; i < imp.listComputadora.size(); i++) {
				System.out.println("La computadora ["+i+"] de marca: "+imp.listComputadora.get(i).getMarca());
			}
		}else {
			System.out.println("No existen computadoras registradas");
		}
		
	}
}
 