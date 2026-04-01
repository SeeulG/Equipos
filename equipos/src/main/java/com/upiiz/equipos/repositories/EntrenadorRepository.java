package com.upiiz.equipos.repositories;

import com.upiiz.equipos.entities.EntrenadorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para EntrenadorEntity.
 * Spring Data JPA genera automáticamente todos los métodos CRUD.
 */
@Repository
public interface EntrenadorRepository extends JpaRepository<EntrenadorEntity, Long> {
}