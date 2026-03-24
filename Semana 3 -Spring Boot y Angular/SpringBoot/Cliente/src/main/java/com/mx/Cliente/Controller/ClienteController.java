 package com.mx.Cliente.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Cliente.Dominio.Cliente;
import com.mx.Cliente.Service.ClienteImplementacion;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;





@RestController//Indica que esta es la clase de web services y que gestionara el rptocolo HTTP, podra recibir peticones
//http y retornar respuestas http
@RequestMapping(path = "/api/Clientes")//Asigna un url un metodo o una clase que contiene metodos, en este caso,
//todos mis metodos llevara el endpoint de /api/Clientes

@CrossOrigin("*")//Por defecto mis rutas viene protegidas y la anotacion de @CrossOrigin me ayuda a configurar
//que dominios si pueden hacer peticiones a mi clase controlador

public class ClienteController {

    @Autowired
    private ClienteImplementacion service;

    /*URL:
    Protocolo://host:puerto/path 
    Ejemplo: http://localhost:8001/api/Clientes*/

    //Listar : http://localhost:8001/api/Clientes/listar
    @GetMapping(path ="listar")
    public List<Cliente> listar() {
        return service.read();
    }

    //Guardar : http://localhost:8001/api/Clientes/guardar
    @PostMapping(path = "guardar")
    public void guardar(@RequestBody Cliente cliente) {
        service.create(cliente);
    }


    //Editar :  http://localhost:8001/api/Clientes/editar
    @PutMapping(path = "editar")
    public void editar(@RequestBody Cliente cliente) {
        service.update(cliente);
    }

    //Eliminar =  http://localhost:8001/api/Clientes/eliminar
    @DeleteMapping(path = "eliminar")
    public void eliminar(@RequestBody Cliente cliente){
        service.delete(cliente);
    }

    //Buscar :  http://localhost:8001/api/Clientes/buscar
    @PostMapping(path = "buscar")
    public Cliente buscar(@RequestBody Cliente cliente) {
        return service.find(cliente);
    }
    

}
