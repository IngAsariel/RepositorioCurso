package Entidades;

public class Videojuego {
	//Declaracion de Parametros
	private int clave; //clave
	private String nombre;
	private String creador;
	private String clasificacion;
	
	
	//Declaracion de constructores
	//Constructor vacio
	public Videojuego() {}

	//Constructor Parametrizado
	public Videojuego(int clave, String nombre, String creador, String clasificacion) {
		super();
		this.clave = clave;
		this.nombre = nombre;
		this.creador = creador;
		this.clasificacion = clasificacion;
	}

	//Declaracion getters and setters
	public int getClave() {
		return clave;
	}

	public void setClave(int clave) {
		this.clave = clave;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCreador() {
		return creador;
	}

	public void setCreador(String creador) {
		this.creador = creador;
	}

	public String getClasificacion() {
		return clasificacion;
	}

	public void setClasificacion(String clasificacion) {
		this.clasificacion = clasificacion;
	}

	//Declaracion toString
	@Override
	public String toString() {
		return "Videojuego [clave=" + clave + ", nombre=" + nombre + ", creador=" + creador + ", clasificacion="
				+ clasificacion + "]\n";
	}
	
}
