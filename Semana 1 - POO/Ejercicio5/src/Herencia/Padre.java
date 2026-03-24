package Herencia;

public class Padre {
	//Declaracion de parametros
	protected String nombre;
	protected String apellido;
	protected int edad;
	protected String genero;
	protected String nacionalidad;
	
	//Declaracion de Constructores
	//Constructor Vacio
	public Padre() {
		
	}
	
	//Constructor Parametrizado
	public Padre(String nombre, String apellido, int edad, String genero, String nacionalidad) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		this.genero = genero;
		this.nacionalidad = nacionalidad;
	}
	
	//Declaracion de Getters and Setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getNacionalidad() {
		return nacionalidad;
	}

	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}
	
	//Declaracion de toString
	@Override
	public String toString() {
		return "Padre [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", genero=" + genero
				+ ", nacionalidad=" + nacionalidad + "]";
	}

	public void trabajar() {
		System.out.println("Trabajo de 4 a 5");
	}
	
}
