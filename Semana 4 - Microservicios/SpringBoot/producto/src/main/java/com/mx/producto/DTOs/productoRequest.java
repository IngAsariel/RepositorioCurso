package com.mx.producto.DTOs;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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
public class productoRequest {

    private Integer idCliente;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 1, max = 100, message = "El nombre no puede contener mas de 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ ]+$", message = "El nombre solo puede contener letras y espacios")
    private String nombre;

    @NotBlank(message = "La descripcion es obligatoria")
    @Size(min = 1, max = 200, message = "La descripcion no puede contener mas de 200 caracteres")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ0-9 ]+$", message = "La descripcion no puede contener caracteres especiales")
    private String descripcion;

    //@NotBlank(message = "El precio es obligatorio")
    //@Pattern(regexp = "^[0-9]+$", message = "El precio solo puede contener datos numericos")
    private Integer precio;

    //@NotBlank(message = "El Stock Actual es obligatorio")
    //@Pattern(regexp = "^[0-9]+$", message = "El Stock Actual solo puede contener datos numericos")
    private Integer stockActual;

    private LocalDateTime deleteAt;
}
