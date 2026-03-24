package com.mx.cliente.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.cliente.DTOs.clienteRequest;
import com.mx.cliente.DTOs.clienteResponse;
import com.mx.cliente.Service.ClienteService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;


//Aqui practicamente vamos a usar el clienteResponse porque son los resultados de las peticiones que hace
//el usuario, tambien hay que recordar que aqui hacemos uso de nuestro servicio
@RestController
@RequestMapping(path = "/Cliente")
@CrossOrigin
public class ClienteController {

    //----Sustituye la anotacion de @RequiredArgsConstructor y tambien nuestro @Autowired----
    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }
    //--------------------Aqui termina el ejemplo de las anotaciones-------------------------

    @PostMapping
    public ResponseEntity<clienteResponse> create(@Valid @RequestBody clienteRequest request){
        //@Valid activa las reglas de validacion definidas en el DTO de clienteRequest
        clienteResponse reponse = service.createCliente(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(reponse);
    }


    @GetMapping
    public ResponseEntity<List<clienteResponse>> read() {
        List<clienteResponse> clientes = service.readClientes();
        return ResponseEntity.ok(clientes);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<clienteResponse> find(@PathVariable Integer id){
        clienteResponse response = service.findCliente(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<clienteResponse> update(@PathVariable Integer id, 
        @Valid @RequestBody clienteRequest request) {
        
        clienteResponse response = service.updateCliente(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<clienteResponse> delete(@PathVariable Integer id){
        service.deleteCliente(id);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }

    //-------------Ruta para detalles(microservicio PEDIDO)--------------
    @GetMapping("/pedidos/{clienteId}")
    public ResponseEntity<?> listarPedidos(@PathVariable Integer clienteId){
        Map<String, Object> listado = service.detalle(clienteId);
        return ResponseEntity.status(HttpStatus.FOUND).body(listado);
    }
}
