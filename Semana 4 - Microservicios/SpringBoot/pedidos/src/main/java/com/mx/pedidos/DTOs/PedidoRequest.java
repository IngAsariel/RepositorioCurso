package com.mx.pedidos.DTOs;

import java.math.BigDecimal;

import com.mx.pedidos.Entity.estadoEnum;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class PedidoRequest {

    private Integer idPedido;

    @NotNull(message = "El ID del cliente no debe ir vacio")//Es parecido al NotBlank solo que es para Integers
    private Integer clienteId;

    @NotNull(message = "El total no debe ir vacio")
    private BigDecimal total;

    @NotNull(message = "El estado es obligatorio")
    //@Pattern(regexp = "PENDIENTE|PROCESANDO|ENTREGADO|CANCELADO", message = "El estado solo puede contener las opciones de PENDIENTE, PROCESADO, ENTREGADO O CANCELADO")
    private estadoEnum estado;


}
