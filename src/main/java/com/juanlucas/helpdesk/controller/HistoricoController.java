package com.juanlucas.helpdesk.controller;

import com.juanlucas.helpdesk.controller.DTO.HistoricoRetornoDTO;
import com.juanlucas.helpdesk.service.HistoricoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/chamados")
@RequiredArgsConstructor
public class HistoricoController {
    private final HistoricoService service;
    @GetMapping("/{idChamado}/historico")
    public ResponseEntity<List<HistoricoRetornoDTO>> pegarTodos(@PathVariable UUID idChamado) {
        return ResponseEntity.ok(service.buscarHistoricoPorChamado(idChamado).stream().map(
                historico -> new HistoricoRetornoDTO(Map.of(historico.getAutor().getId(), historico.getAutor().getNome()), historico.getDescricao(), historico.getStatusatual(),historico.getHoraDaAlteracao()))
                        .toList()
                );
    }
}
