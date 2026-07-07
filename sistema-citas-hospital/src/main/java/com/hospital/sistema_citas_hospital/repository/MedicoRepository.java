package com.hospital.sistema_citas_hospital.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.sistema_citas_hospital.model.Medico;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

    Optional<Medico> findByCedula(String cedula);

    Optional<Medico> findByEmail(String email);
}