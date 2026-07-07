package com.hospital.sistema_citas_hospital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hospital.sistema_citas_hospital.model.Medico;
import com.hospital.sistema_citas_hospital.service.MedicoService;

@Controller
@RequestMapping("/medicos")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    // Listar médicos
    @GetMapping
    public String listarMedicos(Model model) {
        model.addAttribute("medicos", medicoService.listarTodos());
        return "listaMedicos";
    }

    // Mostrar formulario
    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("medico", new Medico());
        return "formularioMedico";
    }

    // Editar médico
    @GetMapping("/editar/{id}")
    public String editarMedico(@PathVariable Long id, Model model) {
        model.addAttribute("medico", medicoService.obtenerPorId(id));
        return "formularioMedico";
    }

    @PostMapping("/guardar")
    public String guardarMedico(@ModelAttribute Medico medico, Model model) {
        if (medico.getNombre() == null || medico.getNombre().isBlank()
            || medico.getCedula() == null || medico.getCedula().isBlank()
            || medico.getEspecialidad() == null || medico.getEspecialidad().isBlank()
            || medico.getTelefono() == null || medico.getTelefono().isBlank()
            || medico.getEmail() == null || medico.getEmail().isBlank()) {
                model.addAttribute("error", "Todos los campos son obligatorios.");
                model.addAttribute("medico", medico);
                return "formularioMedico";
        }
        
        if (!medico.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            model.addAttribute("error", "El correo electrónico no es válido.");
            model.addAttribute("medico", medico);
            return "formularioMedico";
        }

        if (medico.getId() == null && medicoService.existeEmail(medico.getEmail())) {
            model.addAttribute("error", "Ya existe un médico con ese correo.");
            model.addAttribute("medico", medico);
            return "formularioMedico";
        }
        
        if (medico.getId() == null && medicoService.existeCedula(medico.getCedula())) {
            model.addAttribute("error", "Ya existe un médico con esa cédula.");
            model.addAttribute("medico", medico);
            return "formularioMedico";
        }

        medicoService.guardar(medico);
        return "redirect:/medicos";
    }

    // Desactivar médico
    @GetMapping("/desactivar/{id}")
    public String desactivar(@PathVariable Long id) {
        medicoService.desactivar(id);
        return "redirect:/medicos";
    }
}