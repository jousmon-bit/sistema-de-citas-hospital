package com.hospital.sistema_citas_hospital.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hospital.sistema_citas_hospital.model.Disponibilidad;
import com.hospital.sistema_citas_hospital.model.Medico;
import com.hospital.sistema_citas_hospital.repository.DisponibilidadRepository;

@Service
public class DisponibilidadService {

    private final DisponibilidadRepository disponibilidadRepository;

    public DisponibilidadService(DisponibilidadRepository disponibilidadRepository) {
        this.disponibilidadRepository = disponibilidadRepository;
    }

    public List<Disponibilidad> listarTodas() {
        return disponibilidadRepository.findAll();
    }

    public Disponibilidad obtenerPorId(Long id) {
        return disponibilidadRepository.findById(id).orElse(null);
    }

    public Disponibilidad guardar(Disponibilidad disponibilidad) {
        return disponibilidadRepository.save(disponibilidad);
    }

    public void eliminar(Long id) {
        disponibilidadRepository.deleteById(id);
    }

    public List<Disponibilidad> listarPorMedico(Medico medico) {
        return disponibilidadRepository.findByMedico(medico);
    }

    public List<Disponibilidad> listarDisponibles() {
        return disponibilidadRepository.findByOcupadaFalse();
    }
}