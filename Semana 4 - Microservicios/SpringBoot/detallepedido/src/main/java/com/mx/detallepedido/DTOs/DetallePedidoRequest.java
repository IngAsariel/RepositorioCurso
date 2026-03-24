package com.mx.detallepedido.DTOs;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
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
public class DetallePedidoRequest {

    private Integer idDetalle;

    @NotNull(message = "El ID Pedido es obligatorio")
    private Integer pedidoId;

    @NotNull(message = "El ID Producto es obligatorio")
    private Integer productoId;

    @NotNull(message = "La Cantidad es obligatoria")
    private Integer cantidad;

    @NotNull(message = "El Precio Unitario es obligatortio")
    private BigDecimal precioUnitario;
}
