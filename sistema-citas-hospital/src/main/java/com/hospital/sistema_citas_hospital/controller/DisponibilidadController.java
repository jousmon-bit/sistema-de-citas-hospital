package com.hospital.sistema_citas_hospital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hospital.sistema_citas_hospital.model.Disponibilidad;
import com.hospital.sistema_citas_hospital.service.DisponibilidadService;
import com.hospital.sistema_citas_hospital.service.MedicoService;

@Controller
@RequestMapping("/disponibilidades")
public class DisponibilidadController {

    private final DisponibilidadService disponibilidadService;
    private final MedicoService medicoService;

    public DisponibilidadController(DisponibilidadService disponibilidadService,
                                    MedicoService medicoService) {
        this.disponibilidadService = disponibilidadService;
        this.medicoService = medicoService;
    }

    @GetMapping
    public String listarDisponibilidades(Model model) {
        model.addAttribute("disponibilidades", disponibilidadService.listarTodas());
        return "listaDisponibilidades";
    }

    @GetMapping("/nueva")
    public String mostrarFormulario(Model model) {
        model.addAttribute("disponibilidad", new Disponibilidad());
        model.addAttribute("medicos", medicoService.listarTodos());
        return "formularioDisponibilidad";
    }

    @GetMapping("/editar/{id}")
    public String editarDisponibilidad(@PathVariable Long id, Model model) {
        model.addAttribute("disponibilidad", disponibilidadService.obtenerPorId(id));
        model.addAttribute("medicos", medicoService.listarTodos());
        return "formularioDisponibilidad";
    }

    @PostMapping("/guardar")
    public String guardarDisponibilidad(@ModelAttribute Disponibilidad disponibilidad, Model model) {

    if (disponibilidad.getMedico() == null || disponibilidad.getMedico().getId() == null
            || disponibilidad.getFecha() == null
            || disponibilidad.getHoraInicio() == null
            || disponibilidad.getHoraFin() == null) {
                model.addAttribute("error", "Todos los campos son obligatorios.");
                model.addAttribute("disponibilidad", disponibilidad);
                model.addAttribute("medicos", medicoService.listarTodos());
                return "formularioDisponibilidad";
    }

    if (!disponibilidad.getHoraFin().isAfter(disponibilidad.getHoraInicio())) {
        model.addAttribute("error", "La hora de fin debe ser mayor que la hora de inicio.");
        model.addAttribute("disponibilidad", disponibilidad);
        model.addAttribute("medicos", medicoService.listarTodos());
        return "formularioDisponibilidad";
    }

    disponibilidadService.guardar(disponibilidad);
    return "redirect:/disponibilidades";
}

    @GetMapping("/eliminar/{id}")
    public String eliminarDisponibilidad(@PathVariable Long id) {
        disponibilidadService.eliminar(id);
        return "redirect:/disponibilidades";
    }
}