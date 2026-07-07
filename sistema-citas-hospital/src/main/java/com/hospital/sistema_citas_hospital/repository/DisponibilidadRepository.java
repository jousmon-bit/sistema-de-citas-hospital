package com.hospital.sistema_citas_hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.sistema_citas_hospital.model.Disponibilidad;
import com.hospital.sistema_citas_hospital.model.Medico;

public interface DisponibilidadRepository extends JpaRepository<Disponibilidad, Long> {

    List<Disponibilidad> findByMedico(Medico medico);

    List<Disponibilidad> findByOcupadaFalse();
}