package com.juanlucas.helpdesk.controller.DTO;

import com.juanlucas.helpdesk.enums.StatusChamado;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

public record HistoricoRetornoDTO(Map<UUID, String> autor, String descricao, StatusChamado status, LocalDateTime horadaAlteracao) {
}
