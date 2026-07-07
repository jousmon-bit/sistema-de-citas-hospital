package com.hospital.sistema_citas_hospital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hospital.sistema_citas_hospital.model.Usuario;
import com.hospital.sistema_citas_hospital.service.UsuarioService;

@Controller
public class RegistroController {

    private final UsuarioService usuarioService;

    public RegistroController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/registro")
    public String mostrarRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    @PostMapping("/registro")
    public String registrarUsuario(@ModelAttribute Usuario usuario, Model model) {

        if (usuario.getNombre() == null || usuario.getNombre().isBlank()
            || usuario.getCedula() == null || usuario.getCedula().isBlank()
            || usuario.getContacto() == null || usuario.getContacto().isBlank()
            || usuario.getEmail() == null || usuario.getEmail().isBlank()
            || usuario.getPassword() == null || usuario.getPassword().isBlank()) {

                model.addAttribute("error", "Todos los campos son obligatorios.");
                model.addAttribute("usuario", usuario);
                return "registro";

        }

        if (!usuario.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            model.addAttribute("error", "El correo electrónico no es válido.");
            model.addAttribute("usuario", usuario);
            return "registro";
        }

        if (usuarioService.existeEmail(usuario.getEmail())) {
            model.addAttribute("error", "Ya existe un usuario con ese correo.");
            model.addAttribute("usuario", usuario);
            return "registro";
        }

        if (usuarioService.existeCedula(usuario.getCedula())) {
            model.addAttribute("error", "Ya existe un usuario con esa cédula.");
            model.addAttribute("usuario", usuario);
            return "registro";
        }

        usuario.setRol("USUARIO");
        usuarioService.guardar(usuario);

        return "redirect:/login";
    }
}