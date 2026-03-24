package EstaticosYConstantes;

public class Pueba {

	public static void main(String[] args) {
		
		//instanciar Principal
		Main obj = new Main();
		
		//Acceder a los miembros
		System.out.println("Valor de una variable mediante una instancia "+obj.frase2);
		System.out.println("Valor de una variable a traves de una clase "+Main.frase1);

	}

}
