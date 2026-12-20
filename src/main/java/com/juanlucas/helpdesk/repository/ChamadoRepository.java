package com.juanlucas.helpdesk.repository;

import com.juanlucas.helpdesk.enums.StatusChamado;
import com.juanlucas.helpdesk.model.entity.Chamado;
import com.juanlucas.helpdesk.model.entity.Historico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ChamadoRepository extends JpaRepository<Chamado, UUID>, JpaSpecificationExecutor<Chamado> {
    @Query("SELECT c.status FROM Chamado c WHERE c.id = :id")
    StatusChamado verificarStatusChamado(@Param("id") UUID id);

    @Query("SELECT c.historico FROM Chamado c WHERE c.id = :id")
    Optional<List<Historico>> findByIdComHistorico(@Param("id") UUID id);

    @Query("Select count(c) FROM Chamado c")
    Integer countAll();

    @Query("SELECT count(c) FROM Chamado c WHERE c.status = :status")
    Integer countAllByStatus(@Param("status") StatusChamado status);
}
