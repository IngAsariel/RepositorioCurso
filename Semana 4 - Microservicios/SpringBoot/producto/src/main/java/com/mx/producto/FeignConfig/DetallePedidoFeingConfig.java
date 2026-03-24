package com.mx.producto.FeignConfig;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mx.producto.DTOs.DetallePedidoDTO;

@FeignClient(name = "detallepedido", url = "http://localhost:8013/DetallePedidos")
public interface DetallePedidoFeingConfig {
    @GetMapping("/listarDetallePedidoPorProducto/{productoId}")
    public List<DetallePedidoDTO> listarPorDetallePedido(@PathVariable Integer productoId);
}
