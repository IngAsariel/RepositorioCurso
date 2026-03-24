package Principal;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

import Entidad.Alumno;

public class Main {

	public static void main(String[] args) {
		
		//Declarar Lista
		List<Alumno> lista = new ArrayList<Alumno>();
		
		//Agregar alumnos a la lista;
		lista.add(new Alumno(123456, "Asariel", "Estrada", "Lopez", 25, "Medicina", "UTEC"));
		lista.add(new Alumno(298765, "Carlos", "Hernandez", "Torres", 20, "Lic. Derecho", "IPN"));
		lista.add(new Alumno(334455, "Sofia", "Martinez", "Vazquez", 23, "Arquitectura", "Tec de Monterrey"));
		lista.add(new Alumno(556677, "Luis", "Garcia", "Perez", 19, "Lic. Psicologia", "UANL"));
		lista.add(new Alumno(778899, "Elena", "Rodriguez", "Soto", 21, "Lic. Administración", "IBERO"));
		lista.add(new Alumno(112233, "Jorge", "Ruiz", "Castillo", 24, "Ing. Industrial", "BUAP"));
		lista.add(new Alumno(998877, "Daniela", "Morales", "Flores", 20, "Lic. Nutricion", "UDLAP"));
		
		/* Sintaxis de una expresion Lambda(funciones de flecha)
		 * (arg1) -> {cuerpo}
		 * (tipo1, tipo2, arg1) -> {cuerpo}
		 */
		
		//Imprimir los nombres de los alumnos
		lista.forEach(
				(alu) -> {System.out.println("Nombre del alumno " + alu.getNombre() + " " + alu.getaPaterno());
		});
		
		//Imprimir el datalle de los alumnos con filtros(solo los alumnos d euna universidad)
		
		/* Streams son como una tuberia de agua, el  agua fluye por la tuberia y se transforma
		 * Stream: Flujo de datos;
		 * 3 partes principales:
		 * 1. Fuente: de donde vienen los datos(list, array, etc)
		 * 2. Operaciones: Lo que hacemos con los datos (filtrarlos, transformarlos)
		 * 3. Terminal: El resultado final(cuando mandamos a imprimir el resultado)
		 */
		System.out.println("---------------DETALLE ALUMNO---------------");
		lista.stream().filter(alu -> alu.getUniversidad().equalsIgnoreCase("UTEC"))
			.forEach(alumno -> System.out.println("Nombre: "+ alumno.getNombre() + " " +alumno.getaPaterno()
			+ " estudia " + alumno.getCarrera() + " en la universidad " + alumno.getUniversidad()));
		
		//Expresion lambda con interfaces funcionales
		ISaludo mensaje = (saludo, despedida) -> saludo + " y " + despedida;
		
		System.out.println(mensaje.saludar("Hola con expresiones Lambda", "Hasta Luego"));
		
		//Filtrar alumnos con edad mayor a 22
        System.out.println("---- ALUMNOS MAYORES DE 22 ----");
        lista.stream().filter(alu -> alu.getEdad() > 22)
             .forEach(alu -> System.out.println("Nombre: " + alu.getNombre() + " Edad: " + alu.getEdad()));
        
        //Filtrar alumnos cuyo nombre comienza con "A"
        System.out.println("---- ALUMNOS CON LA LETRA A----");
        lista.stream().filter(alu -> alu.getNombre().startsWith("A"))
             .forEach(alu -> System.out.println(alu.getNombre()));
        
        //Ordenar alumnos por nombre (A-Z)
        /*
         *sorted : ordena los elementos del Stream.
         *Comparator.comparing(Objeto::getSubObj) indica que la comparación se hace tomando el atributo subObj de cada Object.
         *El orden por defecto es ascendente (A-Z).
         */
        System.out.println("---- ALUMNOS ORDENADOS POR NOMBRE ----");
        lista.stream().sorted(Comparator.comparing(Alumno::getNombre))
             .forEach(alu -> System.out.println(alu.getNombre()));
        
        //Contar alumnos de la carrera de Medicina
        long aMedicina = lista.stream().filter(alu -> alu.getCarrera().equalsIgnoreCase("Medicina"))
             .count();
        System.out.println("----ALUMNOS EN MEDICINA----");
        System.out.println("Total: " + aMedicina);
        
        //Mapear nombres a mayúsculas
        //.toUpperCase() Convierte los valores alfabeticos a mayusculas
        System.out.println("----NOMBRES DE MINUSCULAS A MAYUSCULAS----");
        lista.stream().map(alu -> alu.getNombre().toUpperCase())
             .forEach(System.out::println);
        
        //Calcular promedio de edades
        /*
         * .mapToInt(Object::getIntObj)
		 * Extrae el entero de cada Object y la convierte en un flujo de enteros (IntStream).
         *.average() Calcula el promedio de los enteros.
         */
        double promedio = lista.stream().mapToInt(Alumno::getEdad)
               .average()
               .orElse(0);
        System.out.println("----PROMEDIO EDAD----");
        System.out.println("Promedio Total: " + promedio);

	}

}
