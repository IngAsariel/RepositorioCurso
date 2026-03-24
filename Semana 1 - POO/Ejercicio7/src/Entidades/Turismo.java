package Entidades;

public class Turismo extends Vehiculo{

	//Declaracion de atributos
	private String noAsientos;
	
	//Metodo personalizado
	public String mostrarDatos() {
		return "Automovil:\n" + "Marca: " + this.marca + "\nSubMarca: " + this.subMarca + 
					"\nModelo: "+this.modelo + "\nNumero de Cilindros: " + this.noAsientos;
		}
	
	//Constructor Vacio
	public Turismo() {}

	//Constructor Parametrizado con Herencia
	public Turismo(String marca, String subMarca, String modelo, String noAsientos) {
		super(marca, subMarca, modelo);
		this.noAsientos = noAsientos;
	}

	//Declaracion de getters and setters
	public String getNoAsientos() {
		return noAsientos;
	}

	public void setNoAsientos(String noAsientos) {
		this.noAsientos = noAsientos;
	}

	//Declaracion de ToString con herencia
	@Override
	public String toString() {
		return "Turismo [marca=" + marca + ", subMarca=" + subMarca + ", modelo=" + modelo + ", noAsientos="
				+ noAsientos + "]\n";
	}
	
	
}
