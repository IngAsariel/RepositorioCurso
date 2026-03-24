package Entidades;

public class Alumno {
	//Declaracion de atributos
		private int matricula;//primaryKey
		private String nombre;
		private String apellido;
		private int edad;
		private String genero;
		private String carrera;
		
		//Declaracion de Constructores
		
		//Construstor vacio
		public Alumno() {}
		
		//Constructor Parametrizado
		public Alumno(int matricula, String nombre, String apellido, int edad, String genero, String carrera) {
			super();
			this.matricula = matricula;
			this.nombre = nombre;
			this.apellido = apellido;
			this.edad = edad;
			this.genero = genero;
			this.carrera = carrera;
		}
		
		//Declaracion del constructor sobrecarga
		public Alumno(int matricula) {
			this.matricula = matricula;
		}
		
		//Declaracion de Getters and Setters
		public int getMatricula() {
			return matricula;
		}

		public void setMatricula(int matricula) {
			this.matricula = matricula;
		}

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public String getApellido() {
			return apellido;
		}

		public void setApellido(String apellido) {
			this.apellido = apellido;
		}

		public int getEdad() {
			return edad;
		}

		public void setEdad(int edad) {
			this.edad = edad;
		}

		public String getGenero() {
			return genero;
		}

		public void setGenero(String genero) {
			this.genero = genero;
		}

		public String getCarrera() {
			return carrera;
		}

		public void setCarrera(String carrera) {
			this.carrera = carrera;
		}
		
		//Declaracion del toString
		@Override
		public String toString() {
			return "Alumno [matricula=" + matricula + ", nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad
					+ ", genero=" + genero + ", carrera=" + carrera + "]\n";
		}
}
