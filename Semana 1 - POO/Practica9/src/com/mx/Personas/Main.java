package com.mx.Personas;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
   
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce tu nombre ");
        String nombre = sc.nextLine();

        System.out.print("Introduce tu edad ");
        int edad = sc.nextInt();

        System.out.print("Introduce tu sexo (H/M) ");
        char sexo = sc.next().charAt(0);

        System.out.print("Introduce tu peso (kg) ");
        double peso = sc.nextDouble();

        System.out.print("Introduce la altura (m) ");
        double altura = sc.nextDouble();

        //Instanciar Persona
        //Objeto con parametros por teclado
        Persona persona1 = new Persona(nombre, edad, sexo, peso, altura);
        //Objeto con parametros por teclado pero sin el peso y la altura
        Persona persona2 = new Persona(nombre, edad, sexo);
        //Objeto con parametros por defecto
        Persona persona3 = new Persona();
        persona3.setNombre("Adriel");
        persona3.setEdad(28);
        persona3.setSexo('H');
        persona3.setPeso(100);
        persona3.setAltura(1.94);

        // Mostrar resultados
        mostrarInfo(persona1);
        mostrarInfo(persona2);
        mostrarInfo(persona3);

        sc.close();
    }

    private static void mostrarInfo(Persona persona) {
        int imc = persona.calcularIMC();
        switch (imc) {
        case -1:
            System.out.println("El paciente: " + persona.getNombre() + " esta por debajo de su peso ideal");
            break;
        case 0:
            System.out.println("El paciente: " +persona.getNombre() + " esta en su peso ideal");
            break;
        case 1:
            System.out.println("El paciente: " +persona.getNombre() + " tiene sobrepeso");
            break;
        default:
            System.out.println("Error al calcular el IMC");
            break;
        }

        if (persona.esMayorDeEdad()) {
            System.out.println("El pacinte: " + persona.getNombre() + " es mayor de edad");
        } else {
            System.out.println("El pacinte: " + persona.getNombre() + " no es mayor de edad");
        }

        System.out.println(persona);

    }
}

