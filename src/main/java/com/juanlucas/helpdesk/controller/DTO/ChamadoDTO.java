package com.juanlucas.helpdesk.controller.DTO;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.juanlucas.helpdesk.Enum.CategoriaChamado;
import com.juanlucas.helpdesk.Enum.PrioridadeChamado;
import com.juanlucas.helpdesk.Model.Entity.Chamado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ChamadoDTO(
        @NotBlank(message = "O titulo deve ser preenchido!")
        String titulo,
        @NotBlank(message = "A descrição deve ser preenchida!")
        String descricao,
        @NotNull(message = "A categoria deve ser preenchida!")
        CategoriaChamado categoria,
        @NotNull(message = "A prioridade deve ser preenchida!")
        PrioridadeChamado prioridade,
        @NotBlank(message = "O chamado precisa ter um Criador válido!")
        UUID usuarioCriadorId,
        UUID idChamado) {
    public Chamado mapearparaChamado() {
        var c = new Chamado();
        c.setTitulo(this.titulo);
        c.setDescricao(this.descricao);
        c.setCategoria(categoria);
        c.setPrioridade(prioridade);
        return c;
    }
}
