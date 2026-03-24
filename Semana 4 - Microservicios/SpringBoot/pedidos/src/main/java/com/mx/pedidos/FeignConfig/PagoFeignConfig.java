package com.mx.pedidos.FeignConfig;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
//Es una anotacion para configurar mi microservivo como cliente HTTP de otro
//microservicio, me solicita el nombre, puerto y path del microservicio que consumira
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mx.pedidos.DTOs.PagoDTO;
@FeignClient(name = "pagos", url = "http://localhost:8014/Pago")
public interface PagoFeignConfig {

    @GetMapping("/listarPorPedido/{pedidoId}")
    public List<PagoDTO> listarPorPedidos(@PathVariable Integer pedidoId);
}
