package com.mx.detallepedido.Entity;



import java.math.BigDecimal;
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
@Table(name = "DETALLE_PEDIDO")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@SQLDelete(sql = "UPDATE DETALLE_PEDIDO SET DELETE_AT = CURRENT_TIMESTAMP WHERE ID_DETALLE= ?")
@SQLRestriction("DELETE_AT IS NULL")
public class DetallePedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDetalle;

    @Column(name = "PEDIDO_ID", columnDefinition = "NUMBER NOT NULL")
    private Integer pedidoId;

    @Column(name = "PRODUCTO_ID", columnDefinition = "NUMBER NOT NULL")
    private Integer productoId;

    @Column(name = "CANTIDAD", columnDefinition = "NUMBER")
    private Integer cantidad;

    @Column(name = "PRECIO_UNITARIO", columnDefinition = "NUMBER")
    private BigDecimal precioUnitario;

    @Column(name = "DELETE_AT")
    private LocalDateTime deleteAt;

}
