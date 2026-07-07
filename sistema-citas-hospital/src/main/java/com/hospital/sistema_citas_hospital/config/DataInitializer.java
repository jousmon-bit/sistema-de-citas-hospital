package com.hospital.sistema_citas_hospital.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.hospital.sistema_citas_hospital.model.Usuario;
import com.hospital.sistema_citas_hospital.repository.UsuarioRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        if (usuarioRepository.findByEmail("admin@hospital.com").isEmpty()) {

            Usuario admin = new Usuario();
            admin.setNombre("Administrador");
            admin.setCedula("111111111");
            admin.setContacto("88888888");
            admin.setEmail("admin@hospital.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRol("ADMIN");

            usuarioRepository.save(admin);
        }

        if (usuarioRepository.findByEmail("usuario@hospital.com").isEmpty()) {

            Usuario usuario = new Usuario();
            usuario.setNombre("Usuario");
            usuario.setCedula("222222222");
            usuario.setContacto("88889999");
            usuario.setEmail("usuario@hospital.com");
            usuario.setPassword(passwordEncoder.encode("usuario123"));
            usuario.setRol("USUARIO");

            usuarioRepository.save(usuario);
        }
    }
}