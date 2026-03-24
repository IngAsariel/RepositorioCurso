package com.mx.examencliente.Service;

import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;

import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.examencliente.DTOs.ClienteResponseDto;
import com.mx.examencliente.Entity.Cliente;
import com.mx.examencliente.FeignConfig.ClienteFeign;

import java.security.MessageDigest;

@Service
public class ClienteService {

    @Autowired
    private ClienteFeign clienteFeign;

    // public String generarSha512(String operacion, Double importe, String cliente) {
    //     try {
    //         String concatenado = operacion + importe + cliente;
    //         MessageDigest md = MessageDigest.getInstance("SHA-512");
    //         byte[] hashBytes = md.digest(concatenado.getBytes(StandardCharsets.UTF_8));

    //         StringBuilder sb = new StringBuilder();
    //         for (byte b : hashBytes) {
    //             sb.append(String.format("%02x", b));
    //         }
    //         return sb.toString();
    //     } catch (NoSuchAlgorithmException e) {
    //         throw new RuntimeException("Error generando SHA-512", e);
    //     }
    // }

    // public boolean validarSha(String operacion, Double importe, String cliente, String sha) {
    //     String calcularSha = generarSha512(operacion, importe, cliente);
    //     return calcularSha.equalsIgnoreCase(sha);
    // }

    // public ClienteResponseDto crearCliente(Cliente cliente) {
    //     if (!validarSha(cliente.getOperacion(), cliente.getImporte(), cliente.getCliente(), cliente.getSha())) {
    //         throw new IllegalArgumentException("SHA inválido");
    //     }
    //     return clienteFeign.guardarCliente(cliente);
    // }

    public ClienteResponseDto crearCliente(Cliente cliente){
        String concatenado = cliente.getOperacion() + cliente.getImporte() + cliente.getCliente();
        String shaGenerado = DigestUtils.sha512Hex(concatenado);

        if (!shaGenerado.equals(cliente.getSha())) {
            throw new IllegalArgumentException("SHA inválido: "+ shaGenerado);
        }


        return clienteFeign.guardarCliente(cliente);
    }
}
