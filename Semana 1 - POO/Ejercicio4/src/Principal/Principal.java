package Principal;

import Entidades.Fruta;
import Entidades.Juguete;
import Implementacion.ImplementacionFruta;

public class Principal {

	public static void main(String[] args) {
		//Instanciar Fruta
		Fruta f1 = new Fruta("Naranja", "Naranja", 1, 30, "Todo el Anio");
		Fruta f2 = new Fruta("Mango", "Verde", 1, 20, "Verano");
		Fruta f3 = new Fruta("Sandia", "Verde", 1, 15, "Todo el Anio");
		
		//Implementacion
		ImplementacionFruta impF = new ImplementacionFruta();
		
		//Variable auxiliar
		Fruta auxF = null;
		
		//Guardar
		impF.create(f1.getNombre(), f1);
		impF.create(f2.getNombre(), f2);
		impF.create(f3.getNombre(), f3);
		
		//Leer
		impF.read();
		
		//Buscar
		//Casteo: cambio de datos
		auxF = (Fruta) impF.find(f1.getNombre());//Se aplica cuando tenemos diferentes objetos
		System.out.println("Encontrado " + auxF);
		
		//Eliminar
		auxF = (Fruta) impF.find(f2.getNombre());//Se debe buscar primero el objeto para poder almacenarlo
		                                         //en nuestra avribale auxF y asi poder usar la implementacion
		                                         // para usar el metodo de delete
		impF.delete(auxF.getNombre());
		impF.read();
		
		//Contar
		impF.count();
		
//		//Instancia Juguete
//		System.out.println("-------------JUEGUETE------------");
//		Juguete toy = new Juguete(5236L, "Barbie", "Mattel", "Rosa", 600, "+3");
//		Juguete toy1 = new Juguete(7852L, "HotWheels", "HotWheels", "Rojo", 20, "+5");
//		Juguete toy2 = new Juguete(35347L, "Bloques", "Lego", "MultiColor", 3500, "+5");
		
		
	}
}
