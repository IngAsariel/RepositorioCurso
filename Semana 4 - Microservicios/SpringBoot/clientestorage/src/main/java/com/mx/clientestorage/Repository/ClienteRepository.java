package com.mx.clientestorage.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.clientestorage.Entity.ClienteStorage;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteStorage, Integer>{

    
}
