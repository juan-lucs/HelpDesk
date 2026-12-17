package com.juanlucas.helpdesk.repository;

import com.juanlucas.helpdesk.model.entity.ComentarioChamado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface ComentariosChamadoRepository extends JpaRepository<ComentarioChamado, UUID> {
    @Query("SELECT c FROM ComentarioChamado c WHERE c.chamadoDono.id = :idChamado")
    List<ComentarioChamado> findAllById(UUID idChamado);
}
