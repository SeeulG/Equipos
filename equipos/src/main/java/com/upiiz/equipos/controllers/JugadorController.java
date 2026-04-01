package com.upiiz.equipos.controllers;

import com.upiiz.equipos.entities.JugadorEntity;
import com.upiiz.equipos.services.JugadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * Controlador MVC para las operaciones CRUD de Jugadores.
 *
 * Mapeo de rutas:
 *   GET  /jugadores              → Lista todos los jugadores
 *   GET  /jugadores/agregar      → Muestra formulario para crear
 *   POST /jugadores/agregar      → Procesa el formulario de creación
 *   GET  /jugadores/actualizar/{id} → Muestra formulario de edición
 *   POST /jugadores/actualizar/{id} → Procesa el formulario de edición
 *   GET  /jugadores/eliminar/{id}   → Muestra confirmación de eliminación
 *   POST /jugadores/eliminar/{id}   → Ejecuta la eliminación
 */
@Controller
@RequestMapping("/jugadores")
public class JugadorController {

    @Autowired
    private JugadorService jugadorService;

    // =============================================
    // READ - Listado de todos los jugadores
    // =============================================
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("jugadores", jugadorService.obtenerTodos());
        return "listado-jugadores"; // → src/main/resources/templates/listado-jugadores.html
    }

    // =============================================
    // CREATE - Mostrar formulario
    // =============================================
    @GetMapping("/agregar")
    public String mostrarFormularioAgregar(Model model) {
        model.addAttribute("jugador", new JugadorEntity()); // objeto vacío para el formulario
        return "agregar-jugador";
    }

    // =============================================
    // CREATE - Procesar formulario
    // =============================================
    @PostMapping("/agregar")
    public String agregar(@ModelAttribute JugadorEntity jugador) {
        jugadorService.guardar(jugador);
        return "redirect:/jugadores"; // Redirige al listado tras guardar
    }

    // =============================================
    // UPDATE - Mostrar formulario con datos existentes
    // =============================================
    @GetMapping("/actualizar/{id}")
    public String mostrarFormularioActualizar(@PathVariable Long id, Model model) {
        Optional<JugadorEntity> jugador = jugadorService.obtenerPorId(id);
        if (jugador.isPresent()) {
            model.addAttribute("jugador", jugador.get());
            return "actualizar-jugador";
        }
        return "redirect:/jugadores"; // Si no existe, regresa al listado
    }

    // =============================================
    // UPDATE - Procesar formulario
    // =============================================
    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id, @ModelAttribute JugadorEntity jugador) {
        jugador.setId(id); // Aseguramos que el ID sea el correcto para hacer UPDATE (no INSERT)
        jugadorService.guardar(jugador);
        return "redirect:/jugadores";
    }

    // =============================================
    // DELETE - Mostrar confirmación
    // =============================================
    @GetMapping("/eliminar/{id}")
    public String mostrarConfirmacionEliminar(@PathVariable Long id, Model model) {
        Optional<JugadorEntity> jugador = jugadorService.obtenerPorId(id);
        if (jugador.isPresent()) {
            model.addAttribute("jugador", jugador.get());
            return "eliminar-jugador";
        }
        return "redirect:/jugadores";
    }

    // =============================================
    // DELETE - Ejecutar eliminación
    // =============================================
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        jugadorService.eliminar(id);
        return "redirect:/jugadores";
    }
}