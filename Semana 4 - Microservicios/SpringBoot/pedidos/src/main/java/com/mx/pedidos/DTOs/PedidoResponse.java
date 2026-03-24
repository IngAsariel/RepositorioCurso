package com.mx.pedidos.DTOs;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.mx.pedidos.Entity.estadoEnum;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class PedidoResponse {

    private Integer idPedido;
    private Integer clienteId;
    private LocalDateTime fechaPedido;
    private BigDecimal total;
    private estadoEnum estado;
    
}
