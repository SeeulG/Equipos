package com.upiiz.equipos.entities;

import jakarta.persistence.*;

/**
 * Entidad que representa la tabla "entrenadores" en la base de datos.
 */
@Entity
@Table(name = "entrenadores")
public class EntrenadorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    // =============================================
    // Constructores
    // =============================================
    public EntrenadorEntity() {}

    public EntrenadorEntity(String nombre) {
        this.nombre = nombre;
    }

    // =============================================
    // Getters y Setters
    // =============================================
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}