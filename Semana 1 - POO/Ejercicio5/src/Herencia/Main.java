package Herencia;

public class Main {
	public static void main(String[] args) {
		
		//Instanciar hijo
		Hijo hijo = new Hijo("Asariel", "Estrada", 26, "Masculino", "Mexicana", "Cafeses", "1.86");
		System.out.println(hijo);
		hijo.setEdad(27);
		hijo.setApellido("Lopez");
		System.out.println(hijo);
		hijo.trabajar();
	}
}
