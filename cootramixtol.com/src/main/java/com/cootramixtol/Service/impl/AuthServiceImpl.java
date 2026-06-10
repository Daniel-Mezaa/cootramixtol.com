package com.cootramixtol.Service.impl;

import com.cootramixtol.Dtos.request.LoginRequest;
import com.cootramixtol.Dtos.response.LoginResponse;
import com.cootramixtol.Entity.Usuario;
import com.cootramixtol.Exception.BusinessException;
import com.cootramixtol.Repository.UsuarioRepository;
import com.cootramixtol.Service.AuthService;
import com.cootramixtol.Util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Value("${app.jwt.expiration}")
    private Long expiration;

    @Autowired
    public AuthServiceImpl(UsuarioRepository usuarioRepository,
                           PasswordEncoder passwordEncoder,
                           JwtUtil jwtUtil) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository
                .findByIdentificacion(request.getIdentificacion())
                .orElseThrow(() -> new BusinessException(
                        "Credenciales incorrectas", HttpStatus.UNAUTHORIZED));

        if (!usuario.getActivo()) {
            throw new BusinessException("Usuario inactivo", HttpStatus.UNAUTHORIZED);
        }

        if (!passwordEncoder.matches(request.getContrasena(), usuario.getContrasena())) {
            throw new BusinessException("Credenciales incorrectas", HttpStatus.UNAUTHORIZED);
        }

        String token = jwtUtil.generarToken(
                usuario.getIdentificacion(),
                usuario.getRol().name()
        );

        return new LoginResponse(
                token,
                usuario.getIdentificacion(),
                usuario.getRol().name(),
                expiration
        );
    }
}