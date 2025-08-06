package com.gestor.gestor_backend.service;

import com.gestor.gestor_backend.Model.User;
import com.gestor.gestor_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;

    public User guardarUsuario(User user) {
        return userRepository.save(user);
    }

    public User buscarPorCorreo(String correo) {
        return userRepository.findByCorreo(correo).orElse(null);
    }

    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        User usuario = buscarPorCorreo(correo);
        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado");
        }
        // Aquí puedes devolver un objeto UserDetails propio o usar el de Spring
        return org.springframework.security.core.userdetails.User
                .withUsername(usuario.getCorreo())
                .password(usuario.getContraseña())
                .roles(usuario.getRol().name())
                .build();
    }
}
