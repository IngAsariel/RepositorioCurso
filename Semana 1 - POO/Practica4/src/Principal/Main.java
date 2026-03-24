package Principal;


import Entidades.Alumno;
import Entidades.Auto;
import Entidades.Perro;
import Implementacion.ImplementacionAlumno;
import Implementacion.ImplementacionAuto;
import Implementacion.ImplementacionPerro;

public class Main {

	public static void main(String[] args) {
		//Instanciar Objetos
		Alumno a1 = new Alumno(1234, "Asariel", "Estrada", 25, "Masculino", "Mecatronica");
		Alumno a2 = new Alumno(2345, "Bryan", "Escobar", 27, "Masculino", "Sistemas");
		Alumno a3 = new Alumno(3456, "Octavio", "Aguilar", 23, "Masculino", "Arquitecto");
		
		Auto auto1 = new Auto("0868BJB", "Ford", "Mustang", 1968, "Rojo", 580000.00);
		Auto auto2 = new Auto("C4636GJD", "Nissan", "Tzuru", 2004, "Blanco", 57000.00);
		Auto auto3 = new Auto("R0811GBH", "Honda", "Civic", 2005, "Gris", 70000.00);
		
		Perro p1 = new Perro(12345, "Moli", "Shitzu", "Hembra", 6);
		Perro p2 = new Perro(23456, "Tatina", "Golden", "Hembra", 10);
		Perro p3 = new Perro(34567, "Bruno", "Rottweiler", "Macho", 11);
		
		//Implementacion
		ImplementacionAlumno impA = new ImplementacionAlumno();
		ImplementacionAuto impAuto = new ImplementacionAuto();
		ImplementacionPerro impP = new ImplementacionPerro();
				
		//Variable auxiliar
		Alumno auxA = null;
		Auto auxAuto = null;
		Perro auxP = null;
				
		//Guardar
		impA.create(a1);
		impA.create(a2);
		impA.create(a3);
		
		impAuto.create(auto1);
		impAuto.create(auto2);
		impAuto.create(auto3);
		
		impP.create(p1);
		impP.create(p2);
		impP.create(p3);
				
		//Leer
		impA.read();
				
		//Buscar
		//Casteo: cambio de datos
		auxA = (Alumno) impA.find(0);//Se aplica cuando tenemos diferentes objetos
		System.out.println("Encontrado " + auxA);
				
		//Eliminar
		impA.delete(1);
		impA.read();
				
		//Contar
		impA.count();
		
		
		
		//Leer
		impAuto.read();
						
		//Buscar
		//Casteo: cambio de datos
		auxAuto = (Auto) impAuto.find(0);//Se aplica cuando tenemos diferentes objetos
		System.out.println("Encontrado " + auxAuto);
						
		//Eliminar
		impAuto.delete(1);
		impAuto.read();
						
		//Contar
		impAuto.count();
		
		
		
		//Leer
		impP.read();
								
		//Buscar
		//Casteo: cambio de datos
		auxP = (Perro) impP.find(0);//Se aplica cuando tenemos diferentes objetos
		System.out.println("Encontrado " + auxP);
								
		//Eliminar
		impP.delete(1);
		impP.read();
								
		//Contar
		impP.count();

	}

}
