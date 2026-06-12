package com.ecommerce.wishlist.service;

import com.ecommerce.wishlist.dto.AuthRequestDTO;
import com.ecommerce.wishlist.entity.User;
import com.ecommerce.wishlist.repository.UserRepository;
import com.ecommerce.wishlist.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de la lógica de autenticación.
 */
@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    /**
     * Valida las credenciales del usuario y retorna un token JWT si son correctas.
     */
    public String login(AuthRequestDTO request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Nota: En un entorno real se debe usar BCrypt o similar.
        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        return jwtUtil.generateToken(user.getUsername());
    }
}