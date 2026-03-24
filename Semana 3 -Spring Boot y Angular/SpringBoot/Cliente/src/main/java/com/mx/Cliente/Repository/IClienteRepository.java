package com.mx.Cliente.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mx.Cliente.Dominio.Cliente;

@Repository//Indica que esta clase es un repositorio y contiene configuracion que puede ayudar a
//configurar otra clase, se define como bean y pasa a ser gestionado por el contenedor de beans
//de Spring y que despues puede ser inyectado en otra clase que necesite de sus configuraciones (metodos)
public interface IClienteRepository extends CrudRepository<Cliente, Integer>{ //Se ponde Integer ya que el id es Numerico, si fuera alfanumerico se colocaria String

    //A este paquete se le conoce como capa de acceso a datos 
    
}
