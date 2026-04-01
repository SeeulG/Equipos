package com.upiiz.equipos.services;

import com.upiiz.equipos.entities.JugadorEntity;
import java.util.List;
import java.util.Optional;

/**
 * Interfaz del servicio para Jugador.
 * Define el contrato de operaciones de negocio disponibles.
 */
public interface JugadorService {

    /** Obtiene todos los jugadores */
    List<JugadorEntity> obtenerTodos();

    /** Busca un jugador por su ID. Retorna Optional vacío si no existe */
    Optional<JugadorEntity> obtenerPorId(Long id);

    /** Guarda un jugador nuevo o actualiza uno existente */
    JugadorEntity guardar(JugadorEntity jugador);

    /** Elimina un jugador por su ID */
    void eliminar(Long id);
}
