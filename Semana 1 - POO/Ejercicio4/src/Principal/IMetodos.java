package Principal;

public interface IMetodos {
	//Declaracion de Metodos
	//Crear
	public void create(Object key, Object value);//Con la clase object podre usar este metodo en las demas clases ya bque todas heredan de la super Clase
	
	//Leer
	public void read();
	
	//Editar
	public void update(Object key, Object value);
	
	//Eliminar
	public void delete(Object key);
	
	//Buscar
	public Object find(Object key);
}
