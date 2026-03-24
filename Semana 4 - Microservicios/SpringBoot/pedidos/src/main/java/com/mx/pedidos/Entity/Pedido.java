package com.mx.pedidos.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@Table(name = "PEDIDOS")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@SQLDelete(sql = "UPDATE PEDIDOS SET DELETE_AT = CURRENT_TIMESTAMP WHERE ID_PEDIDO = ?")
@SQLRestriction("DELETE_AT IS NULL")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPedido;

    @Column(name = "CLIENTTE_ID", columnDefinition = "NUMBER NOT NULL")
    private Integer clienteId;

    @CreationTimestamp //Anotacion para que ingrese la fecha actual cuando se realice la accion
    @Column(name = "FECHA_PEDIDO", columnDefinition = "NVARCHAR2(100) NOT NULL")
    private LocalDateTime fechaPedido;

    @Column(name = "TOTAL", columnDefinition = "NUMBER")
    private BigDecimal total;

    @Column(name = "ESTADO", columnDefinition = "NVARCHAR2(100) NOT NULL")
    @Enumerated(EnumType.STRING)
    private estadoEnum estado;//Se ocupa el Enum para hacer un tipo menu/lista de opciones pero para esto
    //debemos crear un archivo java de tipo ENUM y agregar las opciones en ese mismo archivo

    @Column(name = "DELETE_AT")
    private LocalDateTime deleteAt;
}
