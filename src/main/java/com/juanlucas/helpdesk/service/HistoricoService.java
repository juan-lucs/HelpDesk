package com.juanlucas.helpdesk.service;

import com.juanlucas.helpdesk.enums.StatusChamado;
import com.juanlucas.helpdesk.exception.ChamadoNaoEncontradoException;
import com.juanlucas.helpdesk.exception.UsuarioNaoEncontradoException;
import com.juanlucas.helpdesk.model.entity.Chamado;
import com.juanlucas.helpdesk.model.entity.Historico;
import com.juanlucas.helpdesk.model.entity.Usuario;
import com.juanlucas.helpdesk.repository.ChamadoRepository;
import com.juanlucas.helpdesk.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class HistoricoService {

    private final ChamadoRepository repositoryChamado;
    private final UsuarioRepository repositoryUsuario;

    @Transactional
    public Historico registrarHistorico(Chamado chamado, Usuario autor, String descricao) {

        if (chamado == null || chamado.getId() == null) {
            throw new IllegalArgumentException("Chamado inválido!");
        }

        // busca o chamado gerenciado pelo Hibernate para garantir que a lista está anexada
        var chamadoGerenciado = repositoryChamado.findById(chamado.getId()).orElseThrow(() -> new ChamadoNaoEncontradoException("Chamado não encontrado!"));

        var autorGerenciado = repositoryUsuario.findById(autor.getId()).orElseThrow(() -> new UsuarioNaoEncontradoException("Usuario não encontrado!"));

        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("Descrição do histórico é obrigatória!");
        }

        var historico = new Historico();
        historico.setAutor(autorGerenciado);
        historico.setDescricao(descricao);
        historico.setHoraDaAlteracao(LocalDateTime.now());
        historico.setStatusatual(chamadoGerenciado.getStatus());
        chamadoGerenciado.getHistorico().add(historico);
//        repositoryChamado.save(chamadoGerenciado); Não precisa do .save, porque o Transacional já salva no commit
        return historico;
    }

    @Transactional
    public void registrarAbertura(Chamado chamado) {
        var autor = chamado.getUsuarioCriador();
        String descricao = "Chamado aberto por " + autor.getNome();
        registrarHistorico(chamado, autor, descricao);
    }

    @Transactional
    public void registrarAtribuicaoTecnico(Chamado chamado) {
        var tecnico = chamado.getTecnicoResponsavel().get();
        String descricao = "Chamado atribuído ao técnico " + tecnico.getNome();
        registrarHistorico(chamado, tecnico, descricao);
    }

    @Transactional
    public void registrarAlteracaoStatus(Chamado chamado, Usuario autor, StatusChamado statusAnterior, StatusChamado statusNovo) {
        String descricao = "Status alterado de " + statusAnterior + " para " + statusNovo + " por: " + autor.getNome();
        registrarHistorico(chamado, autor, descricao);
    }

    @Transactional
    public Historico registrarComentario(Chamado chamado, Usuario autor) {
        String descricao = autor.getNome() + " adicionou um comentário";
        return registrarHistorico(chamado, autor, descricao);
    }

    public List<Historico> buscarHistoricoPorChamado(UUID idChamado) {
        var chamado = repositoryChamado.findById(idChamado)
                .orElseThrow(() -> new ChamadoNaoEncontradoException("Chamado não encontrado!"));
        var historico = chamado.getHistorico();
        historico.sort((a, b) -> {
            if (a.getHoraDaAlteracao().isAfter(b.getHoraDaAlteracao())) return -1;
            if (a.getHoraDaAlteracao().isBefore(b.getHoraDaAlteracao())) return 1;
            return 0;
        });
        return historico;
    }

}
