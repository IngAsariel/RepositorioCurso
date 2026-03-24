package EstaticosYConstantes;

public class Main {

	//MiembroEstatico: son metodos o atributos que se asocian a una clase de una instancia
	//Miembros constantes: son variables que durante la ejecucion no cambian
	
	//Mimebro estatico: Variable asociada a una clase
	public static String frase1 = "Miembro estatico";
	
	//Constante o variable final: No cambia despues de la inicialiazcion
	public final String frase2 = "Variable final constante";
	
	//Constante Estatica: Variable final asociada a una clase
	public static final String frase3 = "Variable final estatica";
	
	public static void main(String[] args) {
		
		//Acceso a miembros estaticos directamente desde mi clase
		System.out.println(frase1);
		System.out.println(frase3);
		
		//Ejemplo, calcular el area de un circulo
		float radio = 5;
		double area = calcularAreaCirculo(radio);
		System.out.println("El area del circulo con radio de "+radio+" es de "+area);
		
	}//fin del metodo main
	
	//Metodo estatico asociado a mi clase
	public static double calcularAreaCirculo(float radio) {
		return Math.PI * (radio * radio);
	}

}
