package com.mx.Alumno;


public class Main {

	public static void main(String[] args) {
		//Instanciar alumno
		Alumno a1 = new Alumno(1234, "Asariel", "Estrada", 25, "Masculino", "Mecatronica");
		Alumno a2 = new Alumno(2345, "Bryan", "Escobar", 27, "Masculino", "Sistemas");
		Alumno a3 = new Alumno(3456, "Octavio", "Aguilar", 23, "Masculino", "Arquitecto");
		Alumno a4 = new Alumno(4567, "Yoshelin", "Castañeda", 26, "Femenino", "Leyes");
		Alumno a5 = new Alumno(5678, "Ana", "Hernandez", 30, "Femenino", "Civil");
		
		//Instanciar implementacion
		Implementacion imp = new Implementacion();
		
		//Objeto auxiliar
		Alumno auxA = null;
		
		//Crear
		imp.create(a1);
		imp.create(a2);
		imp.create(a3);
		imp.create(a4);
		imp.create(a5);
		
		//Leer
		imp.read();
		
		//Editar
		auxA = new Alumno(1234);
		auxA = imp.find(auxA);
		auxA.setNombre("Omar");
		auxA.setApellido("Lopez");
		imp.update(auxA);
		System.out.println("Edicion exitosa\n"+ auxA);
		
		//Buscar
		auxA = new Alumno(2345);
		auxA = imp.find(auxA);
		System.out.println("Alumno encontrado:\n" + auxA);
		
		//Eliminar
		auxA = new Alumno(5678);
		imp.delete(auxA);
		System.out.println("El alumno ha sido eliminado");
		
		//Contar
		imp.contar();
		
	}

}
