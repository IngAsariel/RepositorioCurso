package com.mx.cliente.Exceptions;

public class BusinessException extends RuntimeException{

    public BusinessException(String message){
        super(message);
        //pasamos el mensaje de la clase padre para que este disponible en un e.getMessage
    }

    /*Excepcion personalizada para errores de reglas de negocio
    hereda de RunTima exception, para que no sea obligatorio usar tryCatch, al menos que sea necesario */
}
