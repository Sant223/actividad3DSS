package com.santiago.Ea3.repository;

import com.santiago.Ea3.model.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author santi
 */
public interface UsuarioRepository  extends JpaRepository<Usuario, Long>{
    Optional<Usuario> findByEmail(String email);
}
