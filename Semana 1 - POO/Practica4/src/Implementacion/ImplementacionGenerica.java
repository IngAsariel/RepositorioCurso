package Implementacion;

import java.util.ArrayList;
import java.util.List;

import Principal.IMetodos;

public class ImplementacionGenerica implements IMetodos{
	
	//Declaracion de List
	protected List<Object> list = new ArrayList<Object>();
	
	@Override
	public void create(Object object) {
		list.add(object);
		
	}

	@Override
	public void read() {
		System.out.println(list);
		
	}

	@Override
	public void update(int indice, Object object) {
		list.set(indice, object);
		
	}

	@Override
	public void delete(int indice) {
		list.remove(indice);
		
	}

	@Override
	public Object find(int indice) {
		
		return list.get(indice);
	}

}
