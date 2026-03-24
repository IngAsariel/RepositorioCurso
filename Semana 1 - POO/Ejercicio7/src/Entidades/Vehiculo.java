package Entidades;

public class Vehiculo {

	//Declaracion de atributoa
	protected String marca;
	protected String subMarca;
	protected String modelo;
	
	//Metodo personalizado
	public String mostrarDatos() {
		return "Automovil:\n" + "Marca: " + this.marca + "\nSubMarca: " + this.subMarca + 
				"\nModelo: "+this.modelo;
	}
	
	//Constructor vacio
	public Vehiculo() {}

	//Constructor parametrizado
	public Vehiculo(String marca, String subMarca, String modelo) {
		super();
		this.marca = marca;
		this.subMarca = subMarca;
		this.modelo = modelo;
	}

	//Declaracion de getters and setters
	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getSubMarca() {
		return subMarca;
	}

	public void setSubMarca(String subMarca) {
		this.subMarca = subMarca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	//Declaracion de toString
	@Override
	public String toString() {
		return "Vehiculo [marca=" + marca + ", subMarca=" + subMarca + ", modelo=" + modelo + "]\n";
	}
	
	
}
