package com.mx.Auto.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mx.Auto.Dominio.Auto;

@Repository
public interface IAutoRepository extends CrudRepository<Auto, String>{

}
