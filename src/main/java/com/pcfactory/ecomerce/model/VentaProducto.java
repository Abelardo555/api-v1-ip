package com.pcfactory.ecomerce.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ventas_productos")
@Data
@NoArgsConstructor
@AllArgsConstructor


public class VentaProducto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = false, nullable = false)
    private Long ventaId;

    @Column(unique = false, nullable = false)
    private Long productoId;

    @Column(unique = false, nullable = false)
    private Integer cantidad;
}
