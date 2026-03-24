package com.mx.padrehijo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mx.padrehijo.Dominio.Hijo;

@Repository
public interface IHijoRepository extends JpaRepository<Hijo, Integer>{

    //Jpa Repository me permite hacer consultas personalizadas en sql usando @Query
    @Query("SELECT h FROM Hijo h WHERE UPPER(h.hobbie) = UPPER(:hobbie)")//UPPER: Es una operacion SQL que hace que los valores pasen a MAYUSCULAS
                                                                    //h.hobbie representa nuestra columna de la BD y :hobbie representa nuestro valor de nuestra entidad
    public List<Hijo> findByHobbie(@Param("hobbie") String hobbie);
}
