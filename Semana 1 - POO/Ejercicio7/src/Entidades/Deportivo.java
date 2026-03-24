package Entidades;

public class Deportivo extends Vehiculo{

	//Declaracion de atributos
	private String noCilindros;
	
	//Metodo personalizado
	public String mostrarDatos() {
		return "Automovil:\n" + "Marca: " + this.marca + "\nSubMarca: " + this.subMarca + 
				"\nModelo: "+this.modelo + "\nNumero de Cilindros: " + this.noCilindros;
	}
	
	//Constructor vacio
	public Deportivo() {}

	//Constructor Parametrizado con herencia
	public Deportivo(String marca, String subMarca, String modelo, String noCilindros) {
		super(marca, subMarca, modelo);
		this.noCilindros = noCilindros;
	}

	//declaracion de getters ands setters
	public String getNoCilindros() {
		return noCilindros;
	}

	public void setNoCilindros(String noCilindros) {
		this.noCilindros = noCilindros;
	}

	//Declaracion de ToString con herencia
	@Override
	public String toString() {
		return "Deportivo [marca=" + marca + ", subMarca=" + subMarca + ", modelo=" + modelo + ", noCilindros="
				+ noCilindros + "]\n";
	}
	
	
	
}
