package com.pcfactory.ecomerce.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "clientes")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Integer rut;

    @Column(unique = false, nullable = false)
    private Integer digitoVerificador;

    @Column(unique = false, nullable = false)
    private String nombre;

    @Column(unique = false, nullable = false)
    private String apellido;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(unique = true, nullable = true)
    private Integer telefono;

}
