package com.itsqmet.trabajo_en_clase.service;


import com.itsqmet.trabajo_en_clase.model.Usuario;
import com.itsqmet.trabajo_en_clase.respository.UsuarioRepository;
import jakarta.validation.constraints.Max;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;


    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public List<Usuario> obtenerTodos(){return usuarioRepository.findAll();}
    public Optional<Usuario> obtenerPorId(Long id){return usuarioRepository.findById(id);}

    public Optional<String> registrar(Usuario usuario){
        if (usuarioRepository.existsByUsername(usuario.getUsername())){
            return Optional.of("El username ya esta en uso");
        }
        if (usuarioRepository.existsByEmail(usuario.getEmail())){
            return Optional.of("El email ya esta registrado");
        }
        String passwordHasheado= passwordEncoder.encode(usuario.getContraseña());
        usuario.setContraseña(passwordHasheado);
        usuarioRepository.save(usuario);
        return Optional.empty();
    }

    public boolean eliminar(Long id){
        if(usuarioRepository.existsById(id)){
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

