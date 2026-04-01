package com.upiiz.equipos.repositories;

import com.upiiz.equipos.entities.JugadorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para JugadorEntity.
 *
 * Spring Data JPA genera automáticamente la implementación de los métodos CRUD:
 *   - findAll()       → SELECT * FROM jugadores
 *   - findById(id)    → SELECT * FROM jugadores WHERE id = ?
 *   - save(jugador)   → INSERT o UPDATE según si el id existe
 *   - deleteById(id)  → DELETE FROM jugadores WHERE id = ?
 *
 * No necesitas escribir ninguna query SQL para operaciones básicas.
 */
@Repository
public interface JugadorRepository extends JpaRepository<JugadorEntity, Long> {
    // JpaRepository<Entidad, TipoDeLlaveprimaria>
    // Hereda automáticamente todos los métodos CRUD
}