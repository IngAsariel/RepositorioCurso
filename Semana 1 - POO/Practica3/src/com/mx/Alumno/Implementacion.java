package com.mx.Alumno;

import java.util.HashMap;

public class Implementacion implements IMetodos{
	
	//Declaracion de nuestro hashMap
	HashMap<Integer,Alumno> hashAlumno = new HashMap<Integer,Alumno>();
	
	@Override
	public void create(Alumno alumno) {
		hashAlumno.put(alumno.getMatricula(), alumno);
		
	}

	@Override
	public void read() {
		System.out.println(hashAlumno);
		
	}

	@Override
	public void update(Alumno alumno) {
		hashAlumno.put(alumno.getMatricula(), alumno);
		
	}

	@Override
	public void delete(Alumno alumno) {
		hashAlumno.remove(alumno.getMatricula());
		
	}

	@Override
	public Alumno find(Alumno alumno) {
		
		return hashAlumno.get(alumno.getMatricula());
	}
	
	//Declaracion de metodo personalizado
	public void contar() {
		System.out.println("Existen " + hashAlumno.size() + " alumnos");
	}

}
