package com.mx.clientestorage.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "CLIENTE")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class ClienteStorage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCliente;

    @Column(name = "OPERACION", columnDefinition = "NVARCHAR2(20) NOT NULL")
    private String operacion;

    // @Column(name = "IMPORTE", columnDefinition = "NUMBER")
    // private Double importe;

    @Column(name = "IMPORTE", columnDefinition = "NVARCHAR2(100) NOT NULL")
    private String importe;

    @Column(name = "CLIENTE", columnDefinition = "NVARCHAR2(100) NOT NULL")
    private String cliente;

    @Column(name = "REFERENCIA", columnDefinition = "NUMBER")
    private Integer referencia;

    @Column(name = "ESTATUS", columnDefinition = "NVARCHAR2(100)")
    private String estatus;
}
