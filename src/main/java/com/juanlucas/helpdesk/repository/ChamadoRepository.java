package com.juanlucas.helpdesk.repository;

import com.juanlucas.helpdesk.enums.StatusChamado;
import com.juanlucas.helpdesk.model.entity.Chamado;
import com.juanlucas.helpdesk.model.entity.Historico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public interface ChamadoRepository extends JpaRepository<Chamado, UUID>, JpaSpecificationExecutor<Chamado> /* <- isso é para o Specification do Service */ {
    @Query("SELECT c.status FROM Chamado c WHERE c.id = :id")
    StatusChamado verificarStatusChamado(@Param("id") UUID id);

    @Query("SELECT c.historico FROM Chamado c WHERE c.id = :id")
    Optional<List<Historico>> findByIdComHistorico(@Param("id") UUID id);

    @Query(value =  "SELECT s.status, count(c.status) " +
                    "FROM (VALUES ('ABERTO'), ('EM_ATENDIMENTO'), ('FECHADO'), ('AGUARDANDO_USUARIO'), ('CANCELADO')) s(status) " +
            // s(status) é feito para NOMEAR a tabela s e a coluna status,
            // que eu acabei de criar um esse VALUE
                    "LEFT JOIN chamado c ON c.status = s.status GROUP BY s.status", nativeQuery = true)
            // aqui eu faço um LEFT JOIN ligado pelo Status da tabela CHAMADO e pelos status (imaginarios) da tabela provisória que eu criei
            // EU PROTEJO os valores da tabela imaginária, e conto as repetições de cada tipo de status no COUNT(c.status)
    List<Object[]> countAllByStatus();
    //    ↳ ele devolve uma lista de ARRAYS. Não um array nem uma lista.
    //       ↳ serve para devolver uma coluna com cada nome (primeiro valor de cada array), e a quantidade (segundo valor de cada array).
    // TODA ESSA MALUQUICE VEIO DO STACKOVERFLOW, não veio de IA!!!! (eu só pedi pro claude explicar essa tabela provisoria que ele cria, MAS SÓ!!!!)
    //https://stackoverflow.com/questions/64826410/how-to-keep-0-value-entries-when-doing-count-and-groupby-in-sql-server
}
