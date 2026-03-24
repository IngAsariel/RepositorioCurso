package com.mx.Personas;

public class Persona {
    //Declaracion de Constantes
    private static final char sexHombre = 'H';
    private static final char sexMujer = 'M';
    private static final int infPeso = -1;
    private static final int pIdeal = 0;
    private static final int sobrepeso = 1;

    //Declaracion de Atributos privados
    private String nombre;
    private int edad;
    private String dni;
    private char sexo;
    private double peso;
    private double altura;

    //Declaracion de Constructores
    //Constructor vacio
    public Persona() {
    }

    //Constructor parametrizado (Solo con nombre, edad, sexo)
    public Persona(String nombre, int edad, char sexo) {
        this.nombre = nombre;
        this.edad = edad;
        comprobarSexo(sexo);
        this.peso = 0;
        this.altura = 0;
        this.dni = generaDNI();
    }

    //Constructor parametrizado (Solo con nombre, edad, sexo, peso, altura)
    public Persona(String nombre, int edad, char sexo, double peso, double altura) {
        this.nombre = nombre;
        this.edad = edad;
        comprobarSexo(sexo);
        this.peso = peso;
        this.altura = altura;
        this.dni = generaDNI();
    }

    //Declaracion de Métodos Personalizados
    //Metodo para calcular imc
    public int calcularIMC() {
        if (altura <= 0) {
        return pIdeal;//Para que no pueda dividir en cero y de un error 
        }
        double imc = peso / (altura * altura);
        if (imc < 20) {
        	return infPeso;
        }else if (imc <= 25) {
        	return pIdeal;
        }else {
        	return sobrepeso;
        }
    }

    //Metodo para comprobar que es mayor de edad
    public boolean esMayorDeEdad() {
        return edad >= 18;
    }

    //Metodo para comprobar que ingreso el sexo correcto
    private void comprobarSexo(char sexo) {
        if (sexo == sexHombre || sexo == sexMujer) { //Se ocupa el operador or ya que mientras una condicion sea verdadera se cumplira el codigo
            this.sexo = sexo;
        } else {
            this.sexo = sexHombre;
        }
    }

    //Metodo para generar un DNI aleatorio
    private String generaDNI() {
    	/*
    	 * Math.random(): genera un número decimal aleatorio entre 0.0 (inclusive) y 1.0 (exclusivo).
		 * Multiplicación por 100000000: escala ese número para que esté entre 0.0 y 99,999,999.999....
         *Conversión a int con (int): trunca la parte decimal, quedándote con un número entero entre 0 y 99,999,999.
    	 */
        int numero = (int) (Math.random() * 100000000);
        char letra = calcularLetraDNI(numero);
        return String.valueOf(numero) + letra;
    }
    
    //Metodo para convertir los numeros a letras
    private char calcularLetraDNI(int numero) {
    	/*
    	 * Cadena letras: contiene las 23 letras posibles que se asignan a un DNI. El orden es fijo y oficial: "TRWAGMYFPDXBNJZSQVHLCKE".
         *numero % 23: se calcula el resto de dividir el número del DNI entre 23.
         * letras.charAt(...): se obtiene la letra que corresponde a esa posición en la cadena.
    	 */
        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
        return letras.charAt(numero % 23);
    }

    //Métodos set
    public void setNombre(String nombre) { 
    	this.nombre = nombre; 
    }
    
    public void setEdad(int edad) { 
    	this.edad = edad; 
    }
    
    public void setSexo(char sexo) { 
    	comprobarSexo(sexo); 
    }
    
    public void setPeso(double peso) { 
    	this.peso = peso; 
    }
    
    public void setAltura(double altura) { 
    	this.altura = altura; 
    }
    
    //Método getNombre para obtener el nombre
    public String getNombre() { 
    	return nombre; 
    }
    
    //Declaracion de toString
    @Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", edad=" + edad + ", dni=" + dni + ", sexo=" + sexo + ", peso=" + peso
				+ ", altura=" + altura + "]\n";
	}
    
}
