package Principal;

@FunctionalInterface //Este es un marcador especial que indica que esta es una interface funcional
//Interface Funcional: Es una interface con un solo metodo, y se usa para las expresiones lamda

public interface ISaludo {

	//Al utilizar el marcador, la interface esta obligada a tener ese unico metodo
	public String saludar(String saludo, String despedida);
}
