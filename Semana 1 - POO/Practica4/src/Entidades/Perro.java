package Entidades;

public class Perro {
	//Declaracion de atributos
		private int id;
		private String nombre;
		private String raza;
		private String genero;
		private int anio;
		
		//Constrcutor Vacio
		public Perro() {}

		public Perro(int id, String nombre, String raza, String genero, int anio) {
			super();
			this.id = id;
			this.nombre = nombre;
			this.raza = raza;
			this.genero = genero;
			this.anio = anio;
		}

		//Declaracion de Getters and Setters
		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public String getRaza() {
			return raza;
		}

		public void setRaza(String raza) {
			this.raza = raza;
		}

		public String getGenero() {
			return genero;
		}

		public void setGenero(String genero) {
			this.genero = genero;
		}

		public int getAnio() {
			return anio;
		}

		public void setAnio(int anio) {
			this.anio = anio;
		}
		
		//Declaracion de toString
		@Override
		public String toString() {
			return "Perro [id=" + id + ", nombre=" + nombre + ", raza=" + raza + ", genero=" + genero + ", anio=" + anio
					+ "]\n";
		};
}
