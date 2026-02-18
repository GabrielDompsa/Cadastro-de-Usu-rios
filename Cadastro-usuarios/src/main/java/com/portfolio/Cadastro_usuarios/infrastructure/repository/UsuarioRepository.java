package com.portfolio.Cadastro_usuarios.infrastructure.repository;



import com.portfolio.Cadastro_usuarios.infrastructure.entitys.Usuário;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuário, Integer> {

    Optional<Usuário> findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);
}
