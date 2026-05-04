package com.restaurantes.sistema.repository;

import com.restaurantes.sistema.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    List<Usuario> findByNomeContainingIgnoreCase(String nome);
    Optional<Usuario> findByEmail(String email);
    Optional<Usuario> findByLoginAndSenha(String login, String senha);
    boolean existsByEmail(String email);
}
