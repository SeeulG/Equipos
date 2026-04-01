package com.upiiz.equipos.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
 
/**
 * Controlador para la página de inicio.
 * Muestra los links a Jugadores y Entrenadores (como en el mockup).
 */
@Controller
public class HomeController {
 
    @GetMapping("/")
    public String inicio() {
        return "index"; // → src/main/resources/templates/index.html
    }
}