package com.upiiz.equipos.services;

import com.upiiz.equipos.entities.JugadorEntity;
import com.upiiz.equipos.repositories.JugadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementación del servicio JugadorService.
 *
 * Aquí va la lógica de negocio. Actualmente delega directamente al repositorio,
 * pero aquí podrías agregar validaciones, transformaciones, notificaciones, etc.
 */
@Service
public class JugadorServiceImpl implements JugadorService {

    // Spring inyecta automáticamente el repositorio
    @Autowired
    private JugadorRepository jugadorRepository;

    @Override
    public List<JugadorEntity> obtenerTodos() {
        return jugadorRepository.findAll();
    }

    @Override
    public Optional<JugadorEntity> obtenerPorId(Long id) {
        return jugadorRepository.findById(id);
    }

    @Override
    public JugadorEntity guardar(JugadorEntity jugador) {
        // save() hace INSERT si id es null, UPDATE si id ya existe
        return jugadorRepository.save(jugador);
    }

    @Override
    public void eliminar(Long id) {
        jugadorRepository.deleteById(id);
    }
}
