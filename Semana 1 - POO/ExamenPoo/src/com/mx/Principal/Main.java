package com.mx.Principal;
import com.mx.Entidades.Serie;
import com.mx.Entidades.Videojuego;

public class Main {
	
    public static void main(String[] args) {
    	
    	//Declaracion de los Arrays
    	Serie[]listaSeries = new Serie[5];
    	Videojuego[]listaVideojuegos = new Videojuego[5];
    	
    	//Instancia de Series
    	Serie subSerie = new Serie("Breaking Bad", 5, "Drogas", "Michael");
    	Serie subSerie1 = new Serie("The Bing Bang Theory", 12, "Ciencia", "Chuck");
    	Serie subSerie2 = new Serie("Suits", 9, "Drama", "Aaron");
    	Serie subSerie3 = new Serie("The Peaky Blinders", 6, "Crimen", "Otto");
    	Serie subSerie4 = new Serie("The Rookie", 8, "Drama", "Alexi");
    	
    	//Instancia de Videojuegos
    	Videojuego subVideojuego = new Videojuego("Halo 4", 25, "Disparos", "343 Industries");
    	Videojuego subVideojuego1 = new Videojuego("Gears of War 2", 20, "Disparos", "The Coallition");
    	Videojuego subVideojuego2 = new Videojuego("League of Legends", 22, "MOBA", "Riot Games");
    	Videojuego subVideojuego3 = new Videojuego("Devil May Cry 3", 30, "Hack and Slash", "Capcom");
    	Videojuego subVideojuego4 = new Videojuego("Resident Evil 4", 35, "Terror", "Capcom");
    	
    	//Uso del metodo entregar(4 para este ejemplo)
    	subSerie.entregar(); 
    	subSerie1.entregar();
    	subSerie2.entregar();
    	subSerie3.entregar();
    	
    	//Guardado de datos en la estructura de datos
    	listaSeries[0] = subSerie;
    	listaSeries[1] = subSerie1;
    	listaSeries[2] = subSerie2;
    	listaSeries[3] = subSerie3;
    	listaSeries[4] = subSerie4;
    	
    	//Uso del metodo entregar(3 para este ejemplo)
    	subVideojuego.entregar();
    	subVideojuego3.entregar();
    	subVideojuego4.entregar();
        
    	//Guardado de datos en la estructura de datos
    	listaVideojuegos[0] = subVideojuego;
    	listaVideojuegos[1] = subVideojuego1;
    	listaVideojuegos[2] = subVideojuego2;
    	listaVideojuegos[3] = subVideojuego3;
    	listaVideojuegos[4] = subVideojuego4;
    	
    	System.out.println("-------------------------SERIES--------------------------");
    	int contador = 0, contador1= 0;
    	for(Serie s:listaSeries) {
    		if(s.entregado == true) {
    			contador = contador + 1;
    	    	System.out.println("Serie:"+s.getTitulo()+" Estatus:"+s.isEntregado());
    	    	System.out.println("La Serie se va a devolver");
    			s.devolver();
    	    	System.out.println("Serie:"+s.getTitulo()+" Estatus:"+s.isEntregado()+"\n");
    			if(s.entregado == false) {
    				contador1 = contador1 + 1;
    			}
    		}
    	}
    	System.out.println("\nSeries Entregadas: "+contador1);
    	System.out.println("Series Devueltas: "+contador+"\n");
    	
    	System.out.println("----------------------------VIDEOJUEGOS-----------------------------");
    	int contador2 = 0, contador3= 0;
    	for(Videojuego v:listaVideojuegos) {
    		if(v.entregado  == true) {
    			contador2 = contador2 + 1;
    	    	System.out.println("Videojuego:"+v.getTitulo()+" Estatus:"+v.isEntregado());
    	    	System.out.println("El Videojuego se va a devolver");
    			v.devolver();
    	    	System.out.println("Videojuego:"+v.getTitulo()+" Estatus:"+v.isEntregado()+"\n");
    			if(v.entregado  == false) {
    				contador3 = contador3 + 1;
    			}
    		}
    	}
    	System.out.println("\nVideojuegos Entregados: "+contador3);
    	System.out.println("Videojuegos Devueltos: "+contador2+"\n");
    	
    	System.out.println("--------------SERIE CON MAS TEMPORADAS/VIDEOJUEGO CON MAS HORAS ESTIMADAS---------------");
    	subSerie.compareTo(listaSeries);
    	subVideojuego.compareTo(listaVideojuegos);
    }
}
