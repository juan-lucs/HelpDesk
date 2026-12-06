package com.juanlucas.helpdesk.controller.DTO;

import com.juanlucas.helpdesk.Model.Entity.ComentariosChamado;
import jakarta.validation.constraints.NotBlank;

public record ComentarioDTO(
        @NotBlank(message = "O comentário precisa ter um Criador válido!")
        String idAutor,
                            String conteudo,
                            String idChamado) {
    public ComentariosChamado mapearparaChamado() {
        var c = new ComentariosChamado();
        c.setConteudo(conteudo);
        return c;
    }
}
