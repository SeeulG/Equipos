package com.upiiz.equipos.controllers;

import com.upiiz.equipos.entities.EntrenadorEntity;
import com.upiiz.equipos.services.EntrenadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * Controlador MVC para las operaciones CRUD de Entrenadores.
 *
 * Mapeo de rutas:
 *   GET  /entrenadores                  → Lista todos
 *   GET  /entrenadores/agregar          → Formulario de creación
 *   POST /entrenadores/agregar          → Procesa creación
 *   GET  /entrenadores/actualizar/{id}  → Formulario de edición
 *   POST /entrenadores/actualizar/{id}  → Procesa edición
 *   GET  /entrenadores/eliminar/{id}    → Confirmación de eliminación
 *   POST /entrenadores/eliminar/{id}    → Ejecuta eliminación
 */
@Controller
@RequestMapping("/entrenadores")
public class EntrenadorController {

    @Autowired
    private EntrenadorService entrenadorService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("entrenadores", entrenadorService.obtenerTodos());
        return "listado-entrenadores";
    }

    @GetMapping("/agregar")
    public String mostrarFormularioAgregar(Model model) {
        model.addAttribute("entrenador", new EntrenadorEntity());
        return "agregar-entrenador";
    }

    @PostMapping("/agregar")
    public String agregar(@ModelAttribute EntrenadorEntity entrenador) {
        entrenadorService.guardar(entrenador);
        return "redirect:/entrenadores";
    }

    @GetMapping("/actualizar/{id}")
    public String mostrarFormularioActualizar(@PathVariable Long id, Model model) {
        Optional<EntrenadorEntity> entrenador = entrenadorService.obtenerPorId(id);
        if (entrenador.isPresent()) {
            model.addAttribute("entrenador", entrenador.get());
            return "actualizar-entrenador";
        }
        return "redirect:/entrenadores";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id, @ModelAttribute EntrenadorEntity entrenador) {
        entrenador.setId(id);
        entrenadorService.guardar(entrenador);
        return "redirect:/entrenadores";
    }

    @GetMapping("/eliminar/{id}")
    public String mostrarConfirmacionEliminar(@PathVariable Long id, Model model) {
        Optional<EntrenadorEntity> entrenador = entrenadorService.obtenerPorId(id);
        if (entrenador.isPresent()) {
            model.addAttribute("entrenador", entrenador.get());
            return "eliminar-entrenador";
        }
        return "redirect:/entrenadores";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        entrenadorService.eliminar(id);
        return "redirect:/entrenadores";
    }
}