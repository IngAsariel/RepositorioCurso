package com.mx.pedidos.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.mx.pedidos.DTOs.DetallePedidoDTO;
import com.mx.pedidos.DTOs.PagoDTO;
import com.mx.pedidos.DTOs.PedidoRequest;
import com.mx.pedidos.DTOs.PedidoResponse;
import com.mx.pedidos.Entity.Pedido;
import com.mx.pedidos.Exceptions.BusinessException;
import com.mx.pedidos.FeignConfig.PagoFeignConfig;
import com.mx.pedidos.Repository.PedidoRepository;

import jakarta.transaction.Transactional;

@Service
public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository){
        this.repository = repository;
    }

    private PedidoResponse mapToResponse(Pedido pedido){

        return PedidoResponse.builder()
            .idPedido(pedido.getIdPedido())
            .clienteId(pedido.getClienteId())
            .fechaPedido(pedido.getFechaPedido())
            .total(pedido.getTotal())
            .estado(pedido.getEstado())
            .build();
    }

    //-----------------CRUD----------------------
    @Transactional
    public PedidoResponse createP(PedidoRequest request){
        Pedido pedido = new Pedido();
        pedido.setClienteId(request.getClienteId());
        pedido.setTotal(request.getTotal());
        pedido.setEstado(request.getEstado());

        Pedido guardado = repository.save(pedido);
        return mapToResponse(guardado);
    }

    @Transactional
    public List<PedidoResponse> readP(){
        return repository.findAll()
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public PedidoResponse updateP(Integer id, PedidoRequest request){
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Pedido no encontrado por el ID: "+id));
                
        //Pedido pedido = repository.findById(id).orElse(null);
        //if(pedido.getIdPedido().equals(request.getIdPedido())){
            //throw new BusinessException("Pedido no encontrado por el ID: "+id);
        //}

        pedido.setClienteId(request.getClienteId());
        pedido.setEstado(request.getEstado());
        pedido.setTotal(request.getTotal());

        Pedido editado = repository.save(pedido);
        return mapToResponse(editado);

    }

    @Transactional
    public void deleteP(Integer id){
        if(!repository.existsById(id)){
            throw new BusinessException("El pedido a eliminar no se encontro por el ID: "+id);
        }
        repository.deleteById(id);
    }

    //-------------------METODOS PERSONALIZADOS-----------------
    @Transactional
    public PedidoResponse findP(Integer id){
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new BusinessException("El pedido no encontrado con el ID: "+id));
        return mapToResponse(pedido);
    }

    @Transactional
    public List<PedidoResponse> findByCliente(Integer clienteId){
        return repository.findByClienteId(clienteId)
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    //--------------------------------PEDIDOS HTTP----------------------------------------
    @Autowired
    private RestTemplate restTemplate;

    @SuppressWarnings("unchecked")//Paraq ue no aparezcan los Warning
    public List<DetallePedidoDTO> listarDetallePedidoDTOs(Integer pedidoId){
        List<DetallePedidoDTO> detallePedidoDTOs = restTemplate.getForObject("http://localhost:8013/DetallePedidos/listarDetallePedidoPorPedido/"+pedidoId
            , List.class);
    return detallePedidoDTOs;
    }

    public Map<String, Object> detalle(Integer pedidoId){
        Map<String, Object> detalles = new HashMap<>();
        Pedido pedido = repository.findById(pedidoId)
            .orElseThrow( () -> new BusinessException("Pedido no encontrado por el ID: "+pedidoId));
        detalles.put("Pedido", pedido);
        List<DetallePedidoDTO> detallePedidos = listarDetallePedidoDTOs(pedidoId);

        if(detallePedidos.isEmpty()){
            detalles.put("Detalles Mensaje", "No hay detalles para este pedido");
        }
        detalles.put("Detalles", detallePedidos);
        return detalles;
    }

    //-----------------------------PAGOS HTTP CON FEIGN----------------------------
    @Autowired 
    private PagoFeignConfig pago;

    public Map<String, Object> pagoDetalle(Integer pedidoId){
        Map<String, Object> detalles = new HashMap<>();
        if(!repository.existsById(pedidoId)){
            throw new BusinessException("Pedido no existente con el ID: "+pedidoId);
        }else{
            List<PagoDTO> pagos = pago.listarPorPedidos(pedidoId);
            if(pagos.isEmpty()){
                detalles.put("Pago Mensajes: ", "No hay un pago disponible");
            }else{
                detalles.put("Pedido Info", repository.findById(pedidoId));
                detalles.put("Informacion Pago: ", pagos);
            }
        }
        return detalles;
    }
}
