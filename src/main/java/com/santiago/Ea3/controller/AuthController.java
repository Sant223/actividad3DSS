/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.santiago.Ea3.controller;

import com.santiago.Ea3.model.LoginRequest;
import com.santiago.Ea3.model.Usuario;
import com.santiago.Ea3.repository.UsuarioRepository;
import com.santiago.Ea3.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        // 1. Buscar al usuario por email
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(loginRequest.getEmail());
        
        if (usuarioOpt.isEmpty()) {
            return new ResponseEntity<>("Credenciales incorrectas (Email no encontrado)", HttpStatus.UNAUTHORIZED);
        }

        Usuario usuario = usuarioOpt.get();

        // 2. Comparar la contraseña ingresada con la encriptada de la BD
        if (!passwordEncoder.matches(loginRequest.getPassword(), usuario.getPassword())) {
            return new ResponseEntity<>("Credenciales incorrectas (Contraseña errónea)", HttpStatus.UNAUTHORIZED);
        }

        // 3. Si todo está bien, generar el Token JWT
        String token = jwtUtil.generarToken(usuario.getEmail(), usuario.getRol());

        // Responder con el token
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("token", token);
        respuesta.put("email", usuario.getEmail());
        respuesta.put("rol", usuario.getRol());

        return ResponseEntity.ok(respuesta);
    }
}
