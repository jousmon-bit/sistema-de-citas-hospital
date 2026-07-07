package com.hospital.sistema_citas_hospital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hospital.sistema_citas_hospital.service.UsuarioService;

@Controller
public class RecuperacionController {

    private final UsuarioService usuarioService;

    public RecuperacionController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/recuperar")
    public String mostrarFormulario() {
        return "recuperar";
    }

    @PostMapping("/recuperar")
    public String recuperarPassword(
            @RequestParam String email,
            @RequestParam String password,
            Model model) {

        if (usuarioService.obtenerPorEmail(email) == null) {
            model.addAttribute("error", "No existe un usuario con ese correo.");
            return "recuperar";
        }

        usuarioService.cambiarPassword(email, password);

        model.addAttribute("mensaje", "Contraseña actualizada correctamente.");

        return "login";
    }
}