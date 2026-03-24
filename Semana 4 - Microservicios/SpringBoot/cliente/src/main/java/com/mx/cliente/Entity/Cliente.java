package com.mx.cliente.Entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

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
@Table(name = "CLIENTES")
@Getter //Es una anotacion del proyecto lombok que me ayuda a generar los getters de mi clase
@Setter //Es una anotacion del proyecto lombok que me ayuda a generar los setters de mi clase
@NoArgsConstructor //Es una anotacion del proyecto lombok que me ayuda a generar el constructor vacio de mi clase
@AllArgsConstructor //Es una anotacion del proyecto lombok que me ayuda a generar el constructor parametrizado de mi clase
@ToString //Es una anotacion del proyecto lombok que me ayuda a generar el toString de mi clase
@SQLDelete(sql = "UPDATE CLIENTES SET DELETE_AT = SYSDATE WHERE ID_CLIENTE = ?")
//Sobreescribe el comando DELETE de SQL para que en su lugar haga un UPDATE y marque la fecha de borrado
@SQLRestriction("DELETE_AT IS NULL")
//Filtra automaticamente todas las consultas (SELECT) para que solo traiga registros que no hayan sido borrados
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CLIENTE", columnDefinition = "NUMBER")
    private Integer idCliente;

    @Column(name = "NOMBRE", columnDefinition = "NVARCAHR2(100) NOT NULL")
    private String nombre;

    @Column(name = "APELLIDO", columnDefinition = "NVARCAHR2(100) NOT NULL")
    private String apellido;

    @Column(name = "EMAIL", columnDefinition = "NVARCAHR2(100) NOT NULL")
    private String email;

    @Column(name = "TELEFONO", columnDefinition = "NVARCHAR2(10) NOT NULL")
    private String telefono;

    @Column(name = "CALLE", columnDefinition = "NVARCAHR2(100) NOT NULL")
    private String calle;

    @Column(name = "COLONIA", columnDefinition = "NVARCAHR2(100) NOT NULL")
    private String colonia;

    @Column(name = "NUMERO", columnDefinition = "NVARCAHR2(100) DEFAULT 'S/N'")
    private String numero;

    @Column(name = "DELETE_AT")
    private LocalDateTime deleteAt;

}
