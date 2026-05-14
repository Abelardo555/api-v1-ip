package com.pcfactory.ecomerce.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "productos")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 50)
    private String sku;

    @Column(unique = false, nullable = false, length = 20)
    private String nombre;

    @Column(unique = false, nullable = false)
    private Integer stock;

    @Column(unique = false, nullable = false)
    private Integer precio;

    @Column(unique = false, nullable = false)
    private Long marcaId;

    @Column(unique = false, nullable = false)
    private Long modeloId;
}
