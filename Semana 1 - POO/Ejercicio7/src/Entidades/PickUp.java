package Entidades;

public class PickUp extends Vehiculo{

	//Declaracion de atributos
	private String capacidadCarga;
	
	//Metodo personalizado usando la herencia
	public String mostrarDatos() {
		return "Automovil:\n" + "Marca: " + this.marca + "\nSubMarca: " + this.subMarca + 
				"\nModelo: "+this.modelo + "\nCapacidad de carga: " + this.capacidadCarga;
	}
	
	//Constructor vacio
	public PickUp() {}

	//Constructor parametrizado
	public PickUp(String marca, String subMarca, String modelo, String capacidadCarga) {
		super(marca, subMarca, modelo);
		this.capacidadCarga = capacidadCarga;
	}

	//Declaracion de gettes and setters
	public String getCapacidadCarga() {
		return capacidadCarga;
	}

	public void setCapacidadCarga(String capacidadCarga) {
		this.capacidadCarga = capacidadCarga;
	}

	//Declaracion de ToString con herencia
	@Override
	public String toString() {
		return "PickUp [marca=" + marca + ", subMarca=" + subMarca + ", modelo=" + modelo + ", capacidadCarga="
				+ capacidadCarga + "]\n";
	}
	
	
}
