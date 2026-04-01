package com.upiiz.equipos.services;


import com.upiiz.equipos.entities.EntrenadorEntity;
import java.util.List;
import java.util.Optional;

/**
 * Interfaz del servicio para Entrenador.
 */
public interface EntrenadorService {

    List<EntrenadorEntity> obtenerTodos();

    Optional<EntrenadorEntity> obtenerPorId(Long id);

    EntrenadorEntity guardar(EntrenadorEntity entrenador);

    void eliminar(Long id);
}
