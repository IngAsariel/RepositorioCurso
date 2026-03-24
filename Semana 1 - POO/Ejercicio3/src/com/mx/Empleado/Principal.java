package com.mx.Empleado;

public class Principal {

	public static void main(String[] args) {
		
		//Instanciar empleado
		Empleado emp1 = new Empleado(2000, "Yair", "Velasco", 26, 7751902345L, "Finanzas", "Analista de Datos");
		Empleado emp2 = new Empleado(2026, "Alan", "Ruiz", 30, 5512965123l, "TI", "Developer");
		Empleado emp3 = new Empleado(2021, "German", "Gutierrez", 34, 521479332L, "Finanzas", "Aux. Contable");
		Empleado emp4 = new Empleado(2025, "Gerardo", "Coeto", 30, 554655854L, "Finanzas", "Aux. Contable");
		Empleado emp5 = new Empleado(2024, "Jose", "Tolentino",54, 5323424L, "Sistemas", "Soporte Tecnico");
		
		//Instanciar implementacion
		Implementacion imp = new Implementacion();
		
		//Objeto Auxiliar
		Empleado auxE = null;
		
		//Crear
		imp.creat(emp1);
		imp.creat(emp2);
		imp.creat(emp3);
		imp.creat(emp4);
		imp.creat(emp5);
		
		//Leer
		imp.read();
		
		//Buscar
		auxE = new Empleado(2000);//Aqui usamos la sobrecarga del constructor que creamos para asi poder acceder a las claves
		auxE = imp.find(auxE);
		System.out.println("Objeto encontrado\n" +auxE);
		
		//Editar
		auxE = new Empleado(2026);
		auxE = imp.find(auxE);
		auxE.setApellido("Gutierritos");
		auxE.setEdad(31);
		imp.update(auxE);
		System.out.println("Edicion exitosa\n"+ auxE);
		
		//Eliminar
		auxE = new Empleado(2021);
		imp.delete(auxE);
		System.out.println("Lista actualizada");
		imp.read();
		
		//Contar
		imp.count();
		
	}

}
