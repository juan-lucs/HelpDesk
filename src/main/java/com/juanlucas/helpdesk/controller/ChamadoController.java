package com.juanlucas.helpdesk.controller;

import com.juanlucas.helpdesk.enuma.CategoriaChamado;
import com.juanlucas.helpdesk.enuma.PrioridadeChamado;
import com.juanlucas.helpdesk.enuma.StatusChamado;
import com.juanlucas.helpdesk.service.ChamadoService;
import com.juanlucas.helpdesk.controller.DTO.ChamadoDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

// TODO: adequar rotas e DTOs de entrada/resposta; consultar chamados no contrato-api.md.
@RestController
@RequestMapping("/chamados")
@RequiredArgsConstructor
public class ChamadoController {
    private final ChamadoService service;


    @PostMapping("/chamados")
    public ResponseEntity<?> criarChamado(@Valid @RequestBody ChamadoDTO c) {
        var chamadoEntidade = c.mapearparaChamado();
        service.criarChamado(chamadoEntidade, c.usuarioCriadorId());

        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/chamados/{id}").buildAndExpand(chamadoEntidade.getId()).toUri();
        return ResponseEntity.created(location).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChamadoDTO> obterDetalhes(@PathVariable String id) {
        var idChamado = UUID.fromString(id);
        return service.pegarPorId(UUID.fromString(id))
                .map(chamado -> new ChamadoDTO(chamado.getTitulo(), chamado.getDescricao(), chamado.getCategoria(), chamado.getPrioridade(), chamado.getUsuarioCriador().getId(), chamado.getId()))
                .map(dto -> ResponseEntity.ok(dto))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/filtro")
    public ResponseEntity<List<ChamadoDTO>> filtrar(@RequestParam(required = false) String titulo,
                                 @RequestParam(required = false) CategoriaChamado categoria,
                                 @RequestParam(required = false) PrioridadeChamado prioridade,
                                 @RequestParam(required = false) LocalDate dataCriacao,
                                 @RequestParam(required = false) UUID idCriador,
                                 @RequestParam(required = false) UUID idTecnico) {
        List<ChamadoDTO> chamados = service.filtrar(titulo, categoria, prioridade, dataCriacao, idCriador, idTecnico).stream()
        .map(chamado -> new ChamadoDTO(chamado.getTitulo(), chamado.getDescricao(), chamado.getCategoria(), chamado.getPrioridade(), chamado.getUsuarioCriador().getId(), chamado.getId()))
        .toList();
        return ResponseEntity.ok(chamados);
    }

    @PatchMapping("/atribuirTecnicoChamado")
    public ResponseEntity<Void> atribuirTecnico(@RequestParam UUID idChamado, UUID idTecnico) {
        service.atribuirTecnico(idChamado, idTecnico);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/alterarStatus/{id}")
    public ResponseEntity<Void> alterarStatus(@PathVariable("id") UUID idChamado, String statusNovo, UUID idAutorDaAlteracao) {
        service.alterarStatus(idChamado, StatusChamado.valueOf(statusNovo),idAutorDaAlteracao);
        return ResponseEntity.noContent().build();
    }
}
