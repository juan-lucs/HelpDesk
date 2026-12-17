package com.juanlucas.helpdesk.controller.DTO;

import com.juanlucas.helpdesk.enums.CategoriaChamado;
import com.juanlucas.helpdesk.enums.PrioridadeChamado;
import com.juanlucas.helpdesk.enums.StatusChamado;
import com.juanlucas.helpdesk.model.entity.Chamado;
import com.juanlucas.helpdesk.model.entity.Tecnico;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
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
        @NotNull(message = "O chamado precisa ter um Criador válido!")
        UUID usuarioCriadorId,
        StatusChamado status,
        LocalDateTime dataCriacao,
        UUID tecnicoResponsavelId,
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
