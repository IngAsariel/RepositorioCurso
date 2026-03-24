package com.mx.Computadora;

public interface IMetodos {
	
	//Es una plantilla que contiene un grupo de metodos abstractos que se iran implementados por
	//una o mas clases
	
	public void create (Computadora computadora);
	
	public void read();
	
	//Ocupamos del indice para poder editar en este caso
	public void update(int indice, Computadora computadora);
	
	//En el ArrayList para poder eliminar solo te pide el indice
	public void delete(int indice);
	
	public Computadora find(int indice);
	
	//Nota: para saber que valores ocupamos va dependiendo de la accion que vamos a realizar,
	//checar tabla de los ArrayList vista en clase
}
