package com.mx.ClaseAbstracta;

public class Principal {

	public static void main(String[] args) {

		//Instancia de Medico
		Medico medico = new Medico("Jose", "Huerta", 29, 521427447, "UNAM", 5, "Medico Familiar", "Colita de Rana", 700);
		System.out.println(medico);
		medico.trabajar();
		medico.cobrar(medico.getEspecialidad(), medico.getCostoConsulta());
		
		//Instanciar abogado
		Abogado abogado = new Abogado("Juan", "Morales", 26, 890456798, "Buap", 6, "Abogante Litigante", "Buffet Hermanos Hndz", 1500);
		System.out.println(abogado);
		abogado.trabajar();
		abogado.cobrar(abogado.getTipo(), abogado.getHonorarios());
	}

}
