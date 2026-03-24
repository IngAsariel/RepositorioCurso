package com.mx.Empleado;

import java.util.HashMap;

public class Implementacion implements IMetodos{
	
	//Declaracion de HashMap como estructura de datos
	/*Sintaxis
	 * HashMap<Clave, Valor> nombreHash = HashMap<Clave, Valor>
	 * HashMap -> se importa de la libreria de java.util
	 * <> -> operador diamante
	 * Clave -> KeyData: clase contenedora del dato primitivo de mi clave
	 * Valor -> ValueDataType: es el nombre de la clase
	 * nombreHash -> Es el nombre del Hash y es asignado por el programador
	 * new = manda a llamar al constructor por defecto
	 */
	
	//Declaracion del HashMap
	HashMap<Integer, Empleado> hash = new HashMap<Integer, Empleado>();
	
	@Override
	public void creat(Empleado empleado) {
		hash.put(empleado.getNoEmpleado(), empleado);
		
	}

	@Override
	public void read() {
		System.out.println(hash);
		
	}

	@Override
	public void update(Empleado empleado) {
		hash.put(empleado.getNoEmpleado(), empleado);
		
	}

	@Override
	public void delete(Empleado empleado) {
		hash.remove(empleado.getNoEmpleado());
		
	}

	@Override
	public Empleado find(Empleado empleado) {

		return hash.get(empleado.getNoEmpleado());
	}
	
	//Metodo personalizado contar
	public void count() {
		System.out.println("Existen " + hash.size() + " empleados registrados");
	}

}
