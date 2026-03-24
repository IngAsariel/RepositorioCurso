package com.mx.cliente.DTOs;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/*DTO para la captura de datos del cliente
esta se encargara de la validacion de entrada mediante anotaciones */

@Builder//Permitir construir objetos usando el patron de builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class clienteRequest {

    private Integer idCliente;

    @NotBlank(message = "El nombre es obligatorio")//no permite nulos, espacios en blanco o string vacio
    @Size(min = 1, max = 100, message = "El nombre no puede tener mas de 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ ]+$", message = "El nombre solo puede contener letras y espacios")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")//no permite nulos, espacios en blanco o string vacio
    @Size(min = 1, max = 100, message = "El apellido no puede tener mas de 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ ]+$", message = "El apellido solo puede contener letras y espacios")
    private String apellido;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Email no valido")//Verifica que el formato sea usuraio@dominio.com
    private String email;
    
    @NotBlank(message = "El telefono es obligatorio")
    @Pattern(regexp = "\\d{10}", message = "El telefono debe contener 10 digitos")
    private String telefono;

    @NotBlank(message = "La calle es obligatoria")
    @Size(min = 1, max = 100, message = "La calle no puede tener mas de 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ ]+$", message = "La calle solo puede contener letras y espacios")
    private String calle;

    @NotBlank(message = "La colonia es obligatoria")
    @Size(min = 1, max = 100, message = "La colonia no puede tener mas de 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ ]+$", message = "La colonia solo puede contener letras y espacios")
    private String colonia;

    @Size(min = 1, max = 20, message = "El numero no puede contener mas de 20 caracteres")
    @Pattern(regexp = "\\d*", message = "El numero exterior solo puede contener digitos")
    private String numero;

    //Fecha de borrado(usualmente no se recibe del cliente pero se escribe para el mapeo)
    private LocalDateTime deleteAt;
}
