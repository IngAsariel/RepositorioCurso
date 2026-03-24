package com.mx.examencliente.Entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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
public class Cliente {

    @NotBlank(message = "El campo de operacion es Obligatorio")
    @Size(min = 1, max = 20, message = "La operacion no puede contener mas de 20 caracteres")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ]+$", message = "La operacion solo puede contener letras")
    private String operacion;

    //@NotNull(message = "El importe es obligatorio y solo puede conetener caracteres numericos")
    //private Double importe;
    @NotBlank(message = "El importe es obligatorio")
    @Pattern(regexp = "^[0-9]+(\\.[0-9]{1,2})?$", message = "El importe debe ser formato moneda $$$.$$")
    private String importe;

    @NotBlank(message = "El nombre del cliente es obligatorio")
    @Size(min = 1, max = 100, message = "El nombre del cliente solo puede contener 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ ]+$", message = "El nombre cliente solo puede contener letras y espacios")
    private String cliente;

    @NotBlank(message = "El HASH es obligatorio")
    private String sha;
}
