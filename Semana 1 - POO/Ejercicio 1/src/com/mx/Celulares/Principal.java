package com.mx.Celulares;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
	
	public static void main(String[] args) {
		// Metodo que nos permite ejecutar el programa, y nos permite visualizar en
		//una consola las acciones que indiquemos
		
		//Instanciar, crear un objeto con la clase que define el objeto.
		//Aqui estamos usando el Contructor Parametrizado el cual lo llamamos con la palabra reservada 
		//new, y poder definir mi objeto, y automaticamente cel1, puede usar todos los metodos
		//declarados en la clase Celular
		//Nota: Ctrl + space para poder acceder al constructor. tambien nos ayuda para autoescribir varios scripts.
		Celular cel1 = new Celular("Motorola", "Edge 40 Pro", "17209876", "Negro", 11657.34);
		Celular cel2 = new Celular("Oppo", "Find X9 Pro", "65468485445" , "Blanco", 30000d);
		Celular cel3 = new Celular("Huawei", "P30", "1247854257" , "Negro", 1500.50);
		Celular cel4 = new Celular("Motorola","Razr","5856548585","Azul",24500.25);
		Celular cel5 = new Celular("Apple", "12 Pro Max", "3242332", "Morado", 43424.00);
		Celular cel6= new Celular("Google", "Pixel 10","2158458484", "Negro", 10000);
		
		//Creacion de una lista: Es una estructura de datos ordenada
		/*Sintaxis: List<Objeto> nombreLista = new ArrayList<Objeto>();
		 * List -> es una biblioteca de java.util
		 * <> -> operador diamante
		 * <objeto> -> se define sobre que objeto sera la lista
		 * nombreLista -> es el nombre de la lista y es generado por el programador
		 * new -> es una palabra reservada que llama a un constructor 
		 * ArrayList -> es el tipo de arreglo que vamos a utilizar para la lista.
		 * este es un arreglo dinamico que nos permite generar valores nuevos en mi lista
		 * y me ofrece metodos add, remove, set, get
		 */
		List<Celular> listaCelulares = new ArrayList<Celular>();
		
		//Crear un objeto auxiliar
		Celular auxCel = null; //Al ser nulo, cuando lo ocupe, podra tener el valor que yo indique
		
		//Agregar elemntos a la lista
		listaCelulares.add(cel1);
		listaCelulares.add(cel2);
		listaCelulares.add(cel3);
		listaCelulares.add(cel4);
		listaCelulares.add(cel5);
		listaCelulares.add(cel6);
		
//		//Imprimir la informacion de la lista o mostrar
//		System.out.println(listaCelulares);
//		
//		//Buscar un elemento especifico en la lista
//		System.out.println("\nBUSQUEDA\n");
//		auxCel = listaCelulares.get(0); //Las listas se manejan por indices y empiezan en la posicion 0
//		System.out.println("Este es el objeto encontrado\n" + auxCel);
//		
//		//Editar
//		System.out.println("EDITAR");
//		auxCel = listaCelulares.get(1);
//		auxCel.setColor("Amazul");
//		auxCel.setPrecio(1);
//		System.out.println("Objeto Editado\n" + auxCel);
//		
//		//Eliminar
//		System.out.println("Eliminar");
//		listaCelulares.remove(5);
//		System.out.println("Lista Actualizada\n" + listaCelulares);
//		
//		//Limpiar lista
//		listaCelulares.clear();
//		//Validar si esta vacia
//		if(listaCelulares.isEmpty()) {
//			System.out.println("Esta lista esta vacia");
//		}else {
//			System.out.println("Esta lista contiene datos\n" + listaCelulares);
//		}
		
		/*
		 * Actividad de Practica
		 * 1.Generar un nuevo proyecto llamado Practica1
		 * 2.Generar un nuevo paquete
		 * 3.Crear una clase con un objeto diferente a celular
		 * 4.Crear la clase principal para realizar las pruebas correspondientes
		 * 5.Crear por lo menos cinco instancias del objeto
		 * 6.Validar que el CRUD funcione
		 */
		
		//CREAR UN MENU INTERACTIVO PARA MANIPULAR LA LISTA DESDE CONSOLA
		
		Scanner scan = null; //Se utiliza para leer la entrada del usuario
		int menuPrincipal = 0, menuSecundario = 0, indice = 0;
		//Los menus son variables que almacenaran opciones 
		//El indice va a simular el indice de un objeto
		
		//Variables locales: para poder representar los atributos de mi clase y poder crear los
		//objetos desde consola
		String marca, modelo, imei, color;
		double precio;
		
		/*Ciclo do-while: En java es una estructura que permite ejecutar el bloque por lo menos
		 * una vez y este continue su ejecucion hasta cumplir la condicion
		 */
		
		do {
			System.out.println("---------MENU----------");
			System.out.println("1.AGREGAR");
			System.out.println("2.MOSTRAR");
			System.out.println("3.EDITAR");
			System.out.println("4.BUSCAR");
			System.out.println("5.ELIMINAR");
			System.out.println("6.CONTAR");
			System.out.println("7.SALIR");
			System.out.println("\nELIGE UNA OPCION DEL MENU\n");
			scan = new Scanner(System.in);
			menuPrincipal = scan.nextInt();
			
			/*Metodo Switch o metodo case: Es una estructura de control de flujo que nos permite
			 * ejecutar diferentes bloques de codigo basados en el valor de una expresion, tambien
			 * es conocido como metodo case, porque dentro del switch se utilizan diferentes case para
			 * manejar los diferentes casos de una posible expresion*/
			switch(menuPrincipal) {
			case 1:
				System.out.println("-------1.AGREGAR---------");
				System.out.println("Escribe la marca del celular");
				scan = new Scanner(System.in);
				marca = scan.nextLine();
				
				System.out.println("Escribe el modelo del celular");
				scan = new Scanner(System.in);//Cuando lo volvemos a utilizar este limpia el buffer
				modelo = scan.nextLine();
				
				System.out.println("Escribe el imei del celular");
				scan = new Scanner(System.in);
				imei = scan.nextLine();
				
				System.out.println("Escribe el color del celular");
				scan = new Scanner(System.in);
				color = scan.nextLine();
				
				System.out.println("Escribe el precio del celular");
				scan = new Scanner(System.in);
				precio = scan.nextDouble();
				
				//Instancia para crear el objeto
				auxCel = new Celular(marca, modelo, imei, color, precio);
				
				//Guardar Celular
				listaCelulares.add(auxCel);
				System.out.println("Se guardo correctamente el celular");
				break;//Rompemos el case para continuar con el bloque y que no genere bugs
			case 2:
				System.out.println("---------2.MOSTRAR---------");
				System.out.println(listaCelulares);
				break;
			case 3:
				System.out.println("--------3.EDITAR---------");
				System.out.println("Ingrese el Indice del Celular a Editar");
				scan = new Scanner(System.in);
				indice = scan.nextInt();
				
				auxCel = listaCelulares.get(indice);
				System.out.println(auxCel);
				do {
					System.out.println("----MENU EDITAR-----");
					System.out.println("1.Editar Marca");
					System.out.println("2.Editar Modelo");
					System.out.println("3.Editar Imei");
					System.out.println("4.Editar Color");
					System.out.println("5.Editar Precio");
					System.out.println("6.Salir al Menu Principal");
					System.out.println("Elige una Opcion Dentro del Menu");
					scan = new Scanner(System.in);
					menuSecundario = scan.nextInt();
					
					switch(menuSecundario) {
					case 1:
						System.out.println("Escribe la Nueva Marca");
						scan = new Scanner(System.in);
						marca = scan.nextLine();
						auxCel.setMarca(marca);
						System.out.println("La Operacion se ha Realizado Correctamente");
						break;
					case 2:
						System.out.println("Escribe el Nuevo Modelo");
						scan = new Scanner(System.in);
						modelo = scan.nextLine();
						auxCel.setModelo(modelo);
						System.out.println("La Operacion se ha Realizado Correctamente");
						break;
					case 3:
						System.out.println("Escribe el Nuevo Imei");
						scan = new Scanner(System.in);
						imei = scan.nextLine();
						auxCel.setImei(imei);
						System.out.println("La Operacion se ha Realizado Correctamente");
						break;
					case 4:
						System.out.println("Escribe el Nuevo Color");
						scan = new Scanner(System.in);
						color = scan.nextLine();
						auxCel.setColor(color);
						System.out.println("La Operacion se ha Realizado Correctamente");
						break;
					case 5:
						System.out.println("Escribe el Nuevo Precio");
						scan = new Scanner(System.in);
						precio = scan.nextDouble();
						auxCel.setPrecio(precio);
						System.out.println("La Operacion se ha Realizado Correctamente");
						break;
					case 6:
						System.out.println("Regresando al Menu Principal");
						break;
					default:
						System.out.println("Error de Dato, Ingrese un Valor del 1 al 6");
						break;
					}
				}while(menuSecundario != 6);
				
				break;
			case 4:
				System.out.println("--------4.BUSCAR---------");
				System.out.println("Ingrese el Indice del Celular a Buscar");
				scan = new Scanner(System.in);
				indice = scan.nextInt();
				
				auxCel = listaCelulares.get(indice);
				System.out.println("Se Encontro el Celular:\n");
				System.out.println(auxCel);
				break;
			case 5:
				System.out.println("--------5.ELIMINAR---------");
				System.out.println("Ingrese el Indice del Celular a Eliminar");
				scan = new Scanner(System.in);
				indice = scan.nextInt();
				
				auxCel = listaCelulares.remove(indice);
				System.out.println(auxCel);
				System.out.println("El Celular se ha Eliminado Correctamente");
				break;
			case 6:
				System.out.println("--------6.CONTAR---------");
				System.out.println("Existen " + listaCelulares.size() +  " Celulares Registrados");
				break;
			case 7:
				System.out.println("Saliendo de la Aplicacion !Vuelva Pronto!");
				break;
			default:
				System.out.println("Error de Dato, Ingrese un Valor del 1 al 7");
				break;
			}
			
		}while(menuPrincipal !=7);
	}

}
