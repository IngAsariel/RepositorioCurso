package com.mx.cliente.DTOs;
/*Es el DTO de salida para la entidad del cliente
se utiliza para devolver la informacion al cliente/front-end */

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class clienteResponse {

    private Integer idCliente;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String calle;
    private String colonia;
    private String numero;
    private LocalDateTime deleteAt;
}
