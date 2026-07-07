package com.hospital.sistema_citas_hospital.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hospital.sistema_citas_hospital.model.Usuario;
import com.hospital.sistema_citas_hospital.service.UsuarioService;

@Controller
public class PerfilController {

    private final UsuarioService usuarioService;

    public PerfilController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/perfil")
    public String mostrarPerfil(Authentication authentication, Model model) {

        Usuario usuario = usuarioService.obtenerPorEmail(authentication.getName());

        model.addAttribute("usuario", usuario);

        return "perfil";
    }

    @PostMapping("/perfil")
    public String actualizarPerfil(@ModelAttribute Usuario usuario) {

        usuario.setRol("USUARIO");

        usuarioService.guardar(usuario);

        return "redirect:/inicio";
    }
}