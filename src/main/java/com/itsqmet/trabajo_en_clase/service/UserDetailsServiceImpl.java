package com.itsqmet.trabajo_en_clase.service;

import com.itsqmet.trabajo_en_clase.model.Usuario;
import com.itsqmet.trabajo_en_clase.respository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;
    @Override
    public UserDetails  loadUserByUsername (String username)
        throws UsernameNotFoundException{
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(()->
                        new UsernameNotFoundException(
                                "Usuario no encontrado: " + username ));
        return User.withUsername(usuario.getUsername())
                .password(usuario.getContraseña())
                .roles("USER")
                .build();

    }

}
