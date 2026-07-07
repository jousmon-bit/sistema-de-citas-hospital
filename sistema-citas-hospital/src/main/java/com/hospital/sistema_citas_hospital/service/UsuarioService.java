package com.hospital.sistema_citas_hospital.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hospital.sistema_citas_hospital.model.Usuario;
import com.hospital.sistema_citas_hospital.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario obtenerPorId(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public Usuario obtenerPorEmail(String email) {
    return usuarioRepository.findByEmail(email).orElse(null);
}

    public Usuario guardar(Usuario usuario) {
        if (usuario.getId() == null) {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        } else {
            Usuario usuarioExistente = obtenerPorId(usuario.getId());

            if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
                usuario.setPassword(usuarioExistente.getPassword());
            } else {
                usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
            }
        }

        return usuarioRepository.save(usuario);
    }

    public void desactivar(Long id) {
        Usuario usuario = obtenerPorId(id);

        if (usuario != null) {
            usuario.setActivo(false);
            usuarioRepository.save(usuario);
        }
    }

    public void cambiarPassword(String email, String nuevaPassword) {
        Usuario usuario = obtenerPorEmail(email);
        if (usuario != null) {
            usuario.setPassword(passwordEncoder.encode(nuevaPassword));
            usuarioRepository.save(usuario);
        }
    }

    public boolean existeEmail(String email) {
    return usuarioRepository.findByEmail(email).isPresent();
    }

    public boolean existeCedula(String cedula) {
    return usuarioRepository.findByCedula(cedula).isPresent();
    }
}