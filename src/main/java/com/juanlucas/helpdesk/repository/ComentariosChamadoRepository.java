package com.juanlucas.helpdesk.repository;

import com.juanlucas.helpdesk.model.entity.ComentarioChamado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface ComentariosChamadoRepository extends JpaRepository<ComentarioChamado, UUID> {
    @Query("SELECT c FROM ComentarioChamado c WHERE c.chamadoDono.id = :idChamado")
    List<ComentarioChamado> findAllById(UUID idChamado);

    default List<ComentarioChamado> findAllByIdSorted(UUID idChamado) {
        var comentarios = findAllById(idChamado);
        comentarios.sort((a, b) -> {
            if (a.getDataComentario().isAfter(b.getDataComentario())) return -1;
            if (a.getDataComentario().isBefore(b.getDataComentario())) return 1;
            return 0;
        });
        return comentarios;
    }

    // TUdo aqui pode ser trocado por "List<ComentarioChamado> findByChamadoDonoIdOrderByDataComentarioDesc(UUID idChamado);"
    // EU só manti assim porque foi meu pensamento inicial, esqeuci que existe o OrderBy no JPA
}
