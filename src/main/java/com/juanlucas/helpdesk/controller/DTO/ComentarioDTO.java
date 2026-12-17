package com.juanlucas.helpdesk.controller.DTO;

import com.juanlucas.helpdesk.model.entity.ComentarioChamado;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record ComentarioDTO(
        @NotBlank(message = "O comentário precisa ter um Criador válido!")
        UUID idAutor,
                            String conteudo,
        UUID idChamado) {
    public ComentarioChamado mapearparaChamado() {
        var c = new ComentarioChamado();
        c.setConteudo(conteudo);
        return c;
    }
}
