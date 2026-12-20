package com.juanlucas.helpdesk.service;

import com.juanlucas.helpdesk.enums.StatusChamado;
import com.juanlucas.helpdesk.exception.ChamadoFechadoouCanceladoException;
import com.juanlucas.helpdesk.exception.ChamadoNaoEncontradoException;
import com.juanlucas.helpdesk.exception.UsuarioNaoEncontradoException;
import com.juanlucas.helpdesk.model.entity.ComentarioChamado;
import com.juanlucas.helpdesk.repository.ChamadoRepository;
import com.juanlucas.helpdesk.repository.ComentariosChamadoRepository;
import org.springframework.transaction.annotation.Transactional;
import com.juanlucas.helpdesk.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ComentarioService {

    private final ComentariosChamadoRepository repository;
    private final ChamadoRepository repositoryChamado;
    private final UsuarioRepository repositoryUsuario;

    // TODO: registrar comentário no histórico na mesma transação; consultar comentários no contrato-api.md.
    @Transactional
    public void criarComentario(ComentarioChamado com, UUID idChamado, UUID idAutor) throws ChamadoNaoEncontradoException{
        var chamado = repositoryChamado.findById(idChamado).orElseThrow(() -> new ChamadoNaoEncontradoException("Chamado não existe!"));
        var Autor = repositoryUsuario.findById(idAutor).orElseThrow( () -> new UsuarioNaoEncontradoException("Usuario não encontrado!"));
        if ( (repositoryChamado.verificarStatusChamado(chamado.getId()) == StatusChamado.FECHADO) || repositoryChamado.verificarStatusChamado(chamado.getId()) == StatusChamado.CANCELADO ) {
            throw new ChamadoFechadoouCanceladoException("Um chamado " + chamado.getStatus() + " não pode receber comentários!");
        }
            com.setAutor(Autor);
            com.setChamadoDono(chamado);
            chamado.getComentarios().add(com);
            repositoryChamado.findById(chamado.getId()).ifPresent(c -> c.getComentarios().add(com));
            // vai salvar sem o repository.save ao fechar a transação
        // e o comentário também graças ao cascade
    }

    public List<ComentarioChamado> pegarTodos(UUID idChamado) {
        return repository.findAllByIdSorted(idChamado);
    }
}
