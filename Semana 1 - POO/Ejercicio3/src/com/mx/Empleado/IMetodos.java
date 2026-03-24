package com.mx.Empleado;

public interface IMetodos {
	//Declaracion de Metodos
	
	//Crear
	public void creat(Empleado empleado);
	
	//Leer
	public void read();
	
	//Actulizar
	public void update(Empleado empleado);
	
	//Eliminar
	public void delete(Empleado empleado);
	
	//Encontrar
	public Empleado find(Empleado empleado);
	
}
