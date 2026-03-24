package com.mx.Alumno;

public interface IMetodos {
	//Declaracion de Metodos
	
	//Agregar
	public void create(Alumno alumno);
	
	//Leer
	public void read();
	
	//Editar
	public void update(Alumno alumno);
	
	//Eliminar
	public void delete(Alumno alumno);
	
	//Buscar
	public Alumno find(Alumno alumno);
}
