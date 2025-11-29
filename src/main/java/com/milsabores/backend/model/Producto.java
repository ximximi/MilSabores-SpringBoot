package com.milsabores.backend.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="productos")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codigo;
    private String categoria;
    private String nombre;
    private Integer precio;

    @Column(length=1000)
    private String descripcion;
    private String imagen;
    private String icono;

    private Boolean personizable;
    private Integer basePrecioPorPersona;
    private Integer minPersonas;
    private Integer maxPersonas;

    @ElementCollection
    private List<String> coloresGlaseado;
}
