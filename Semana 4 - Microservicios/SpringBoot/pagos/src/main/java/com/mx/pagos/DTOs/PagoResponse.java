package com.mx.pagos.DTOs;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.mx.pagos.Entity.estadoEnum;
import com.mx.pagos.Entity.metodoEnum;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class PagoResponse {
    
    private Integer pedidoId;
    private metodoEnum metodo;
    private LocalDateTime fechaPago;
    private BigDecimal monto;
    private estadoEnum estado;
}
