package com.upiiz.equipos.services;

import com.upiiz.equipos.entities.EntrenadorEntity;
import com.upiiz.equipos.repositories.EntrenadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementación del servicio EntrenadorService.
 */
@Service
public class EntrenadorServiceImpl implements EntrenadorService {

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    @Override
    public List<EntrenadorEntity> obtenerTodos() {
        return entrenadorRepository.findAll();
    }

    @Override
    public Optional<EntrenadorEntity> obtenerPorId(Long id) {
        return entrenadorRepository.findById(id);
    }

    @Override
    public EntrenadorEntity guardar(EntrenadorEntity entrenador) {
        return entrenadorRepository.save(entrenador);
    }

    @Override
    public void eliminar(Long id) {
        entrenadorRepository.deleteById(id);
    }
}
