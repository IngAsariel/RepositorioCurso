package com.mx.Celulares;

public class Celular {

	/*Definicion de los atributos: caracteristicas que definen al objeto
	*generalmente se declaran en private o protect(Si usamos herencia)
	*/
	private String marca; //String es el tipo de dato, y es de tipo cadena
	private String modelo;
	private String imei;
	private String color;
	private double precio;//Double es para manejar numeros con decimales
	//existen tambien int para numeros enteros, long para numeros demasiados largos, etc
	
	//Declaracion de los metodos para definir el comportamiento del objeto
	
	//Constructores: Para inicializar la clase, se crean con el nombre de la clase y
	//los valores que puede inicializar
	
	//Constructor por defecto o vacio;
	public Celular() {
		
	}
	
	//Constructor parametrizado: inicializa la clase con valores especificos
	public Celular(String marca, String modelo, String imei, String color, double precio) {
		this.marca = marca;//Me ayuda e definir que la instancia del objeto, el valor
		//String que yo mande aqui, se refiere a la marca del celular
		this.modelo = modelo;
		this.imei = imei;
		this.color = color;
		this.precio = precio;
	}
	
	//Declaracion de Getters y setters: generalmente los atributos see declaran en
	//private, se crean estos metodos para acceder a los atributos de manera controlada
	
	//Getter: devuelve el valior del atributo
	public String getMarca(){//No se ocupa el void porque vamos a retornar un valor
		return this.marca;
	}
	
	//Setter: modifica el valor del atributo con validaciones
	public void setMarca(String nuevaMarca) {//Ocupamos el void porque vamos a realizar una accion, en este caso modificar el valor
		this.marca = nuevaMarca;//El valor que yo mande como nuevaMarca, se asignara
		                        //como el nuevo valor del atributo
	}
	
	public String getModelo() {
		return this.modelo;
	}
	
	public void setModelo(String nuevoModelo) {
		this.modelo = nuevoModelo;
	}
	
	public String getImei() {
		return this.imei;
	}
	
	public void setImei(String nuevoImei){
		this.imei = nuevoImei;
	}
	
	public String getColor() {
		return this.color;
	}
	
	public void setColor(String nuevoColor) {
		this.color = nuevoColor;
	}
	
	public double getPrecio() {
		return this.precio;
	}
	
	public void setPrecio(double nuevoPrecio) {
		this.precio = nuevoPrecio;
	}
	
	/*ToString: Es un metodo de la super clase de java que nos permite crear una cadena
    *para visualizar los valores de mi clase, o sea convertir en legible lo que yo 
	 defina como objeto*/
	@Override
	public String toString() {
		return "Celular [marca=" + marca + ", modelo=" + modelo + ", imei=" + imei + ", color=" + color + ", precio="
				+ precio + "]\n";
	}
	
	
	
}
