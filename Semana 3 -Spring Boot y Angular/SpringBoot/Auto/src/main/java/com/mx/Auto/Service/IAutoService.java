package com.mx.Auto.Service;

import java.util.List;

import com.mx.Auto.Dominio.Auto;

public interface IAutoService {

    public List<Auto> read();
    
    public void create(Auto auto);

    public void update(Auto auto);

    public void delete(Auto auto);

    public Auto find(Auto auto);
    
}
