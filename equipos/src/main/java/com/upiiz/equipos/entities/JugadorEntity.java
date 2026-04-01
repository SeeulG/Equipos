package com.upiiz.equipos.entities;

import jakarta.persistence.*;

/**
 * Entidad que representa la tabla "jugadores" en la base de datos.
 * JPA/Hibernate se encarga de mapear esta clase a la tabla automáticamente.
 */
@Entity
@Table(name = "jugadores")
public class JugadorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT en MySQL
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 50)
    private String posicion;

    @Column(nullable = false)
    private Integer numero;

    // =============================================
    // Constructores
    // =============================================
    public JugadorEntity() {}

    public JugadorEntity(String nombre, String posicion, Integer numero) {
        this.nombre = nombre;
        this.posicion = posicion;
        this.numero = numero;
    }

    // =============================================
    // Getters y Setters
    // =============================================
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getPosicion() { return posicion; }
    public void setPosicion(String posicion) { this.posicion = posicion; }

    public Integer getNumero() { return numero; }
    public void setNumero(Integer numero) { this.numero = numero; }
}
