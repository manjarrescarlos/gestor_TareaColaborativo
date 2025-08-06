package com.gestor.gestor_backend.service;

import com.gestor.gestor_backend.Model.User;
import com.gestor.gestor_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Guarda un usuario nuevo cifrando su contraseña
    public User guardarUsuario(User user) {
        user.setContraseña(passwordEncoder.encode(user.getContraseña()));
        return userRepository.save(user);
    }

    // Busca usuario por correo
    public User buscarPorCorreo(String correo) {
        return userRepository.findByCorreo(correo).orElse(null);
    }

    // Valida si la contraseña escrita coincide con la almacenada cifrada
    public boolean validarPassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }

    // Para autenticación con Spring Security
    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        User usuario = buscarPorCorreo(correo);
        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado");
        }

        return org.springframework.security.core.userdetails.User
                .withUsername(usuario.getCorreo())
                .password(usuario.getContraseña())
                .roles(usuario.getRol().name())
                .build();
    }
}
