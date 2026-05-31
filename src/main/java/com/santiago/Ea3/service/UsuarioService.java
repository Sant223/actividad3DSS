package com.santiago.Ea3.service;

import com.santiago.Ea3.model.Usuario;
import com.santiago.Ea3.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario registrarUsuario(Usuario usuario) {
        // 1. Encriptar la contraseña
        String passwordEncriptada = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(passwordEncriptada);

        // 2. Validar que el rol sea válido
        String rolFormateado = usuario.getRol().toLowerCase().trim();
        if (!rolFormateado.equals("administrador") && !rolFormateado.equals("docente")) {
            throw new IllegalArgumentException("Error: El rol debe ser 'administrador' o 'docente'.");
        }
        usuario.setRol(rolFormateado);

        // 3. Guardar en la Base de Datos
        return usuarioRepository.save(usuario);
    }

    // Método extra para listar usuarios más adelante
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }
}
