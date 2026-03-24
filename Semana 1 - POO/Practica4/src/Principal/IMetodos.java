package Principal;

public interface IMetodos {
	//Declaracion de Metodos
	//Crear
	public void create(Object object);//Con la clase object podre usar este metodo en las demas clases ya bque todas heredan de la super Clase
	
	//Leer
	public void read();
	
	//Editar
	public void update(int indice, Object object);
	
	//Eliminar
	public void delete(int indice);
	
	//Buscar
	public Object find(int indice);
}
