package com.mx.padrehijo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.padrehijo.Dominio.Padre;

@Repository //Indica que pasa a ser un Bean
public interface IPadreRepository extends JpaRepository<Padre, Integer>{

    //Metodos Personalizados
    public boolean existsByNombreAndApellidoIgnoreCase(String nombre, String apellido);
    public Padre findByNombre(String nombre);

}
