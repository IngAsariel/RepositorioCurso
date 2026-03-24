package com.mx.producto.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.producto.Entity.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer>{

    boolean existsByNombre(String nombre);

    Optional<Producto> findByNombre(String nombre);
}
