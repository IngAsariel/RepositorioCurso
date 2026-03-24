package Implementacion;

//Crear una implementacion especifica para fruta, sin la necesidad de repetir codigo,
//con la palabra extends vamos a heredar todos los metodos de la implementacion generica y tambien
//la declaracion del HashMap
public class ImplementacionFruta extends ImplementacionGenerica{
	
	public void count() {
		System.out.println("Existen " + hash.size() + " frutas en el hash");
	}
}
