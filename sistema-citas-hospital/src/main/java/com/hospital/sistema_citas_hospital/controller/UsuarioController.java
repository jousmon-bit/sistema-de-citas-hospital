package com.hospital.sistema_citas_hospital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hospital.sistema_citas_hospital.model.Usuario;
import com.hospital.sistema_citas_hospital.service.UsuarioService;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Listar usuarios
    @GetMapping
    public String listarUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "listaUsuarios";
    }

    // Mostrar formulario
    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "formularioUsuario";
    }

    // Editar usuario
    @GetMapping("/editar/{id}")
    public String editarUsuario(@PathVariable Long id, Model model) {

        model.addAttribute("usuario",
                usuarioService.obtenerPorId(id));

        return "formularioUsuario";
    }

    // Guardar
    @PostMapping("/guardar")
    public String guardarUsuario(@ModelAttribute Usuario usuario) {

        usuarioService.guardar(usuario);

        return "redirect:/usuarios";
    }

    // Desactivar
    @GetMapping("/desactivar/{id}")
    public String desactivar(@PathVariable Long id) {

        usuarioService.desactivar(id);

        return "redirect:/usuarios";
    }

}