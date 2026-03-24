package com.mx.pedidos.DTOs;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class DetallePedidoDTO {

    private Integer idDetalle;
    private Integer pedidoId;
    private Integer productoId;
    private Integer cantidad;
    private BigDecimal precioUnitario;
}
