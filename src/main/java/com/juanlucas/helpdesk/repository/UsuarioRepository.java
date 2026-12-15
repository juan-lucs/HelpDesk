package com.juanlucas.helpdesk.repository;

import com.juanlucas.helpdesk.model.entity.Tecnico;
import com.juanlucas.helpdesk.model.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {
@Query("SELECT t FROM Usuario t WHERE t.id = :id AND TYPE(t) = Tecnico")
Optional<Tecnico> findTecnicoByid(@Param("id") UUID id);

@Query("SELECT u FROM Usuario u WHERE u.id = :id AND TYPE(u) = Usuario")
Optional<Usuario> findUsuarioByid(@Param("id") UUID id);

@Query("SELECT u FROM Usuario u WHERE TYPE(u) = Tecnico")
List<Tecnico> findAllTecnico();
boolean existsByEmailNormalizado(String email);
@Query("SELECT u FROM Usuario u WHERE TYPE(u) = Usuario")
List<Usuario> findAllUsuario();
}

