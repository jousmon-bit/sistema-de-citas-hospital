package com.hospital.sistema_citas_hospital.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hospital.sistema_citas_hospital.model.Medico;
import com.hospital.sistema_citas_hospital.repository.MedicoRepository;

@Service
public class MedicoService {

    private final MedicoRepository medicoRepository;

    public MedicoService(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    public List<Medico> listarTodos() {
        return medicoRepository.findAll();
    }

    public Medico obtenerPorId(Long id) {
        return medicoRepository.findById(id).orElse(null);
    }

    public Medico guardar(Medico medico) {
        return medicoRepository.save(medico);
    }

    public void desactivar(Long id) {

        Medico medico = obtenerPorId(id);

        if (medico != null) {
            medico.setActivo(false);
            medicoRepository.save(medico);
        }
    }

    public boolean existeEmail(String email) {
        return medicoRepository.findByEmail(email).isPresent();
    }

    public boolean existeCedula(String cedula) {
        return medicoRepository.findByCedula(cedula).isPresent();
    }
}