package com.mx.pagos.DTOs;

import java.math.BigDecimal;

import com.mx.pagos.Entity.estadoEnum;
import com.mx.pagos.Entity.metodoEnum;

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
public class PagoRequest {

    @NotNull(message = "El ID del Pedido es obligatorio")
    private Integer pedidoId;

    @NotNull(message = "El Metodo es obligatorio")
    private metodoEnum metodo;

    @NotNull(message = "El Monto es obligatorio")
    private BigDecimal monto;

    @NotNull(message = "El monto es obligatorio")
    private estadoEnum estado;
    
}
