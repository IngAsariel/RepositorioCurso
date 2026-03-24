package Polimorfismo;

import Entidades.Deportivo;
import Entidades.PickUp;
import Entidades.Turismo;
import Entidades.Vehiculo;

public class Main {

	public static void main(String[] args) {
		//Generar un array(arreglo)
		Vehiculo[]veh = new Vehiculo[4];
		
		veh[0] = new Vehiculo("Honda", "Civic", "2002");
		veh[1] = new Deportivo("Ford", "Mustang GT", "2003", "8");
		veh[2] = new PickUp("Nissan", "Ranger", "2005", "1 Tonelada");
		veh[3] = new Turismo("Mercdes Benz", "Spinter", "2020", "20");
		
		for(Vehiculo auto:veh) {
			System.out.println(auto.mostrarDatos());
			System.out.println(auto);
		}

	}

}
