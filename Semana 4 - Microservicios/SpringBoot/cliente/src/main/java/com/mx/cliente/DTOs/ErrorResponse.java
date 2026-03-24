package com.mx.cliente.DTOs;
/*Aqui l estamos dando practicamente un formato a los
errores que obtengamos por parte del usuario */
import java.util.Map;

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
public class ErrorResponse {

    private String timestamp; //fecha y hora del error formateada string
    private int status;//codigo de estado http
    private String message;//descripcion general del error
    private Map<String, String> errors; //mapadetallado de errores de validacion

    //----------EJEMPLO-----------//
    //La llave suele ser el campo (ejemplo: email)
    //El valor es el mensaje del error(ejemplo: email invalido)
}
