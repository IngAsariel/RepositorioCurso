package com.mx.producto.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.producto.DTOs.DetallePedidoDTO;
import com.mx.producto.DTOs.productoRequest;
import com.mx.producto.DTOs.productoResponse;
import com.mx.producto.Entity.Producto;
import com.mx.producto.Exceptions.BusinessException;
import com.mx.producto.FeignConfig.DetallePedidoFeingConfig;
import com.mx.producto.Repository.ProductoRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    //Metodo Auxiliar entity-response
    private productoResponse mapToResponse(Producto producto){
        return productoResponse.builder()
            .idProducto(producto.getIdProducto())
            .nombre(producto.getNombre())
            .descripcion(producto.getDescripcion())
            .precio(producto.getPrecio())
            .stockActual(producto.getStockActual())
            .build();
    }

    //-------------------CRUD--------------------------
    @Transactional
    public productoResponse createProducto(productoRequest request){
        if(productoRepository.existsByNombre(request.getNombre())){
            throw new BusinessException("El nombre ya se encuentra registrado");
        }
        Producto producto = new Producto();
        producto.setNombre(request.getNombre());
        producto.setDescripcion(request.getDescripcion());
        producto.setPrecio(request.getPrecio());
        producto.setStockActual(request.getStockActual());

        Producto productoGuardado = productoRepository.save(producto);
        return mapToResponse(productoGuardado);
    }

    @Transactional
    public List<productoResponse> readProductos(){
        return productoRepository.findAll()
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public productoResponse updateProducto(Integer idProducto, productoRequest request ){
        Producto producto = productoRepository.findById(idProducto)
            .orElseThrow(() -> new BusinessException("Producto no encontrado por el ID:"+idProducto));

        if(!producto.getNombre().equalsIgnoreCase(request.getNombre()) &&
            productoRepository.existsByNombre(request.getNombre())){
                throw new BusinessException("El nombre ya fuye registrado por otro proveedor");
        }
        producto.setNombre(request.getNombre());
        producto.setDescripcion(request.getDescripcion());
        producto.setPrecio(request.getPrecio());
        producto.setStockActual(request.getStockActual());

        Producto productoActualizado = productoRepository.save(producto);
        return mapToResponse(productoActualizado);
    }

    @Transactional
    public void deleteProducto(Integer idProducto){
        if(!productoRepository.existsById(idProducto)){
            throw new BusinessException("Producto no encontrado por el ID:"+idProducto);
        }
        productoRepository.deleteById(idProducto);
    }

    //---------METODOS PERSONALIZADOS----------
    @Transactional
    public productoResponse findProducto(Integer idProducto){
        Producto producto = productoRepository.findById(idProducto)
            .orElseThrow(() -> new BusinessException("Producto no encontrado por el ID:"+idProducto));
        return mapToResponse(producto);
    }

    //---------------METODO DETALLE PEDIDO CON FEIGN------------------
    @Autowired
    private DetallePedidoFeingConfig detalle;

    public Map<String, Object> productoDetalle(Integer productoId){
        Map<String, Object> detalles = new HashMap<>();
        if(!productoRepository.existsById(productoId)){
            throw new BusinessException("Pedido no existente por el ID: "+productoId);
        }else{
            List<DetallePedidoDTO> detallesPedidos = detalle.listarPorDetallePedido(productoId);
            if(detallesPedidos.isEmpty()){
                detalles.put("Producto mensaje: ", "No hay detalles disponibles");
            }else{
                detalles.put("Producto info: ", productoRepository.findById(productoId));
                detalles.put("Detalle Pedido: ", detallesPedidos);
            }
        }

        return detalles;
    }
}
