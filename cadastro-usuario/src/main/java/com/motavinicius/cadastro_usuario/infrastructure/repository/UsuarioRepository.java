package com.motavinicius.cadastro_usuario.infrastructure.repository;

import com.motavinicius.cadastro_usuario.infrastructure.entitys.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByEmail(String email);

    @Transactional  /*Se der qualquer erro, ele impede que seja deletado*/
    void deleteByEmail(String email);

}
