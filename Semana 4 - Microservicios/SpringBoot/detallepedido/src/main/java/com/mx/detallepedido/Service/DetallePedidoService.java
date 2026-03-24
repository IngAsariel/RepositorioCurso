package com.mx.detallepedido.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.mx.detallepedido.DTOs.DetallePedidoRequest;
import com.mx.detallepedido.DTOs.DetallePedidoResponse;
import com.mx.detallepedido.Entity.DetallePedido;
import com.mx.detallepedido.Exception.BusinessException;
import com.mx.detallepedido.Repository.PedidoDetalleRepository;

import jakarta.transaction.Transactional;

@Service
public class DetallePedidoService {

    private final PedidoDetalleRepository repository;

    public DetallePedidoService(PedidoDetalleRepository repository){
        this.repository = repository;
    }

    //-----------------------CONVERTIR DE ENTIDAD A DTO--------------------------------
    public DetallePedidoResponse mapToResponse(DetallePedido detallePedido){
        return DetallePedidoResponse.builder()
            .idDetalle(detallePedido.getIdDetalle())
            .pedidoId(detallePedido.getPedidoId())
            .productoId(detallePedido.getProductoId())
            .cantidad(detallePedido.getCantidad())
            .precioUnitario(detallePedido.getPrecioUnitario())
            .build();
    }

    //---------------------------------CRUD------------------------------------------
    @Transactional
    public DetallePedidoResponse createDP(DetallePedidoRequest request){
        DetallePedido detallePedido = new DetallePedido();
        detallePedido.setPedidoId(request.getPedidoId());
        detallePedido.setProductoId(request.getProductoId());
        detallePedido.setCantidad(request.getCantidad());
        detallePedido.setPrecioUnitario(request.getPrecioUnitario());

        DetallePedido guardar = repository.save(detallePedido);
        return mapToResponse(guardar);
    }

    @Transactional
    public List<DetallePedidoResponse> read(){
        return repository.findAll()
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public DetallePedidoResponse updateDP(Integer idDetallePedido, DetallePedidoRequest request){
        DetallePedido detallePedido = repository.findById(idDetallePedido)
            .orElseThrow(()-> new BusinessException("No se encontro el detalle del pedido por el ID: "+idDetallePedido));

        detallePedido.setPedidoId(request.getPedidoId());
        detallePedido.setProductoId(request.getProductoId());
        detallePedido.setCantidad(request.getCantidad());
        detallePedido.setPrecioUnitario(request.getPrecioUnitario());

        DetallePedido editado = repository.save(detallePedido);
        return mapToResponse(editado);
    }

    @Transactional
    public void deleteDP(Integer idDetalle){
        if(!repository.existsById(idDetalle)){
            throw new BusinessException("No se encontro el detalle del pedido por el ID: "+idDetalle);
        }
        repository.deleteById(idDetalle);
    }

    //----------------------------Metodos personalizados-------------------------------
    @Transactional
    public DetallePedidoResponse findByIdPedidoDetalle(Integer idDetalle){
        DetallePedido detallePedido = repository.findById(idDetalle)
            .orElseThrow(() -> new BusinessException("No se encontro el detalle del pedido por el ID: "+idDetalle));
        return mapToResponse(detallePedido);
    }

    @Transactional
    public List<DetallePedidoResponse> findByPedido(Integer pedidoId){
        return repository.findByPedidoId(pedidoId)
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public List<DetallePedidoResponse> findByProducto(Integer productoId){
        return repository.findByProductoId(productoId)
        .stream()
        .map(this::mapToResponse)
        .collect(Collectors.toList());
    }

}
