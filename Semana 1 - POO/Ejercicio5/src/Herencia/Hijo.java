package Herencia;

public class Hijo extends Padre{
	
	//Declaracion de Atributos
	private String colorOjos;
	private String altura;
	
	//Declaracion de constructores
	//Constructor vacio
	public Hijo() {}

	//Constructor Parametrisadp
	public Hijo(String nombre, String apellido, int edad, String genero, String nacionalidad, String colorOjos,
			String altura) {
		super(nombre, apellido, edad, genero, nacionalidad);
		this.colorOjos = colorOjos;
		this.altura = altura;
	}

	//Declaracion de Getters and setters
	public String getColorOjos() {
		return colorOjos;
	}

	public void setColorOjos(String colorOjos) {
		this.colorOjos = colorOjos;
	}

	public String getAltura() {
		return altura;
	}

	public void setAltura(String altura) {
		this.altura = altura;
	}
	
	//Declaracion de toString
	@Override
	public String toString() {
		return "Hijo [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", genero=" + genero
				+ ", nacionalidad=" + nacionalidad + ", colorOjos=" + colorOjos + ", altura=" + altura + "]\n";
	}
	

}
