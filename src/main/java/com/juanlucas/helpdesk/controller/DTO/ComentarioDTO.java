package com.juanlucas.helpdesk.controller.DTO;

import com.juanlucas.helpdesk.Model.Entity.ComentariosChamado;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record ComentarioDTO(
        @NotBlank(message = "O comentário precisa ter um Criador válido!")
        UUID idAutor,
                            String conteudo,
        UUID idChamado) {
    public ComentariosChamado mapearparaChamado() {
        var c = new ComentariosChamado();
        c.setConteudo(conteudo);
        return c;
    }
}
