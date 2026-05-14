package com.pcfactory.ecomerce.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.sql.Date;

@Entity
@Table(name = "ventas")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = false, nullable = false)
    private Date fecha;

    @Column(unique = false, nullable = false)
    private Long clienteId;

    @Column(unique = false, nullable = false)
    private Integer subtotal;

    @Column(unique = false, nullable = false)
    private Integer iva;

    @Column(unique = false, nullable = false)
    private Integer total;
}
