package com.mx.examencliente.DTOs;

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
public class ClienteResponseDto {

    private Integer idCliente;
    private String estatus;
    private Integer referencia;
    private String operacion;
}

