package com.mx.clienteproducto.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mx.clienteproducto.Dominio.Cliente;
import com.mx.clienteproducto.Service.ClienteServiceImplements;

@RestController
@RequestMapping(path = "api/Cliente")
@CrossOrigin
public class ClienteController {

    @Autowired
    private ClienteServiceImplements service;

    @PostMapping("guardar")
    public ResponseEntity<?> create(@RequestBody Cliente cliente){
        boolean encontrado = service.existeCliente(cliente.getNombre());
        boolean encontradoId = service.existeIdCliente(cliente.getIdCliente());
        if(encontradoId == true){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El Id ya existe");
        }else if(encontrado == true){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("El cliente "+cliente.getNombre()+" ya existe");
        }else{
            service.create(cliente);
            return ResponseEntity.status(HttpStatus.CREATED).body("El cliente ha sido guardado correctamente");
        }
    }

    @GetMapping("listar")
    public ResponseEntity<List<Cliente>> read(){
        if(service.read().isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }else{
            return ResponseEntity.status(HttpStatus.FOUND).body(service.read());
        }
    }

    @PutMapping("editar")
    public ResponseEntity<String> update(@RequestBody Cliente cliente){
        Cliente encontrado = service.find(cliente.getIdCliente());
        boolean encontradoNombre = service.existeCliente(cliente.getNombre());
        if(encontrado == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El cliente que desea editar no existe");
        }else if(encontradoNombre == true){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("El nombre que desea colocar ya existe");
        }else{
            service.update(cliente);
            return ResponseEntity.status(HttpStatus.FOUND).body("El cliente ha sido editado correctamente");
        }
    }

    @DeleteMapping("eliminar/{idCliente}")
    public ResponseEntity<String> delete(@PathVariable Integer idCliente){
        Cliente encontrado = service.find(idCliente);
        if(encontrado != null){
            service.delete(idCliente);
            return ResponseEntity.status(HttpStatus.OK).body("El cliente se ha eliminado correctamente");
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El cliente que desea eliminar por ID no existe");
        }
    }

    @GetMapping("buscar/{idCliente}")
    public ResponseEntity<?> find(@PathVariable Integer idCliente){
        Cliente encontrado = service.find(idCliente);
        if(encontrado != null){
            return ResponseEntity.ok(service.find(idCliente));
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El usuario que busca por ID no existe");
        }
    }

    @PostMapping("buscarPorNombre")
    public ResponseEntity<?> findByNombre(@RequestParam String nombre){
        Cliente encontrado = service.findNombreCliente(nombre);
        if(encontrado == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El cliente que busca por su nombre no existe");
        }else{
            return ResponseEntity.ok(encontrado);
        }
    }

}
