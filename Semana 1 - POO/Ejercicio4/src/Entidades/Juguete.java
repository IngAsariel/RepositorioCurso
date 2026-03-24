package Entidades;

public class Juguete {
	//Declaracion de Atributos
	private Long sku;//Clave
	private String nombre;
	private String fabricante;
	private String color;
	private double precio;
	private String edad;
	
	//Declaracion de Constructores
	//Constructor vacio
	public Juguete() {}
	
	//Constructor Parametrizado
	public Juguete(Long sku, String nombre, String fabricante, String color, double precio, String edad) {
		super();
		this.sku = sku;
		this.nombre = nombre;
		this.fabricante = fabricante;
		this.color = color;
		this.precio = precio;
		this.edad = edad;
	}
	
	//Declaracion Getters and Setters
	public Long getSku() {
		return sku;
	}

	public void setSku(Long sku) {
		this.sku = sku;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getFabricante() {
		return fabricante;
	}

	public void setFabricante(String fabricante) {
		this.fabricante = fabricante;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public String getEdad() {
		return edad;
	}

	public void setEdad(String edad) {
		this.edad = edad;
	}

	//Declaracion de toString
	@Override
	public String toString() {
		return "Jueguete [sku=" + sku + ", nombre=" + nombre + ", fabricante=" + fabricante + ", color=" + color
				+ ", precio=" + precio + ", edad=" + edad + "]\n";
	}
	
}
