//package com.juanlucas.helpdesk.service;
//
//import com.juanlucas.helpdesk.enums.CategoriaChamado;
//import com.juanlucas.helpdesk.enums.EspecialidadeEnum;
//import com.juanlucas.helpdesk.enums.PrioridadeChamado;
//import com.juanlucas.helpdesk.enums.StatusChamado;
//import com.juanlucas.helpdesk.exception.ChamadoFechadoouCanceladoException;
//import com.juanlucas.helpdesk.exception.ChamadocomTecnicojaResponsavelException;
//import com.juanlucas.helpdesk.model.entity.Chamado;
//import com.juanlucas.helpdesk.model.entity.Tecnico;
//import com.juanlucas.helpdesk.model.entity.Usuario;
//import com.juanlucas.helpdesk.repository.ChamadoRepository;
//import com.juanlucas.helpdesk.repository.UsuarioRepository;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.UUID;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//@SpringBootTest
//@Transactional
//class ChamadoServiceTest {
//
//    @Autowired
//    private ChamadoService service;
//
//    @Autowired
//    private ChamadoRepository chamadoRepository;
//
//    @Autowired
//    private UsuarioRepository usuarioRepository;
//
//    private Usuario criarUsuario() {
//        Usuario usuario = new Usuario();
//        usuario.setNome("Usuário teste");
//        usuario.setEmail("usuario-" + UUID.randomUUID() + "@example.com");
//        return usuarioRepository.save(usuario);
//    }
//
//    private Tecnico criarTecnico() {
//        Tecnico tecnico = new Tecnico();
//        tecnico.setNome("Técnico teste");
//        tecnico.setEmail("tecnico-" + UUID.randomUUID() + "@example.com");
//        tecnico.setEspecialidade(EspecialidadeEnum.values()[0]);
//        return usuarioRepository.save(tecnico);
//    }
//
//    private Chamado criarChamado() {
//        Chamado chamado = new Chamado();
//        chamado.setTitulo("Chamado de teste");
//        chamado.setDescricao("Descrição do chamado de teste");
//        chamado.setCategoria(CategoriaChamado.SOFTWARE);
//        chamado.setPrioridade(PrioridadeChamado.MEDIA);
//        chamado.setDataCriacao(LocalDateTime.now());
//        return chamado;
//    }
//
//    @Test
//    void deveDefinirDataDeCriacaoAoCriarChamado() {
//        Usuario usuario = criarUsuario();
//        Chamado chamado = new Chamado();
//        chamado.setTitulo("Novo chamado");
//        chamado.setDescricao("Descrição");
//        chamado.setCategoria(CategoriaChamado.SOFTWARE);
//        chamado.setPrioridade(PrioridadeChamado.MEDIA);
//
//        service.criarChamado(chamado, usuario.getId());
//
//        assertNotNull(chamado.getDataCriacao());
//    }
//
//    @Test
//    void deveAtribuirTecnicoEAlterarStatus() {
//        Usuario usuario = criarUsuario();
//        Tecnico tecnico = criarTecnico();
//        Chamado chamado = criarChamado();
//        service.criarChamado(chamado, usuario.getId());
//        service.atribuirTecnico(chamado.getId().toString(), tecnico.getId().toString());
//
//        Chamado atualizado = chamadoRepository.findById(chamado.getId()).orElseThrow();
//        assertEquals(StatusChamado.EM_ATENDIMENTO, atualizado.getStatus());
//        assertEquals(tecnico.getId(), atualizado.getTecnicoResponsavel().getId());
//    }
//
//    @Test
//    void deveFiltrarChamadosPelosIdsDoCriadorEDoTecnico() {
//        var criador = criarUsuario();
//        var outroCriador = criarUsuario();
//        var tecnico = criarTecnico();
//        var chamado = criarChamado();
//        var chamadoSemTecnico = criarChamado();
//        var chamadoDeOutroCriador = criarChamado();
//        service.criarChamado(chamado, criador.getId());
//        service.criarChamado(chamadoSemTecnico, criador.getId());
//        service.criarChamado(chamadoDeOutroCriador, outroCriador.getId());
//        service.atribuirTecnico(chamado.getId().toString(), tecnico.getId().toString());
//        service.atribuirTecnico(chamadoDeOutroCriador.getId().toString(), tecnico.getId().toString());
//
//        var filtrados = service.filtrar(null, null, null, null, criador.getId(), tecnico.getId());
//
//        assertEquals(List.of(chamado.getId()), filtrados.stream().map(Chamado::getId).toList());
//    }
//
//    @Test
//    void deveImpedirAtribuicaoQuandoChamadoJaTemTecnico() {
//        Usuario usuario = criarUsuario();
//        Tecnico tecnico = criarTecnico();
//        Chamado chamado = criarChamado();
//        chamado.setTecnicoResponsavel(tecnico);
//        service.criarChamado(chamado, usuario.getId());
//
//        assertThrows(ChamadocomTecnicojaResponsavelException.class,
//                () -> service.atribuirTecnico(chamado.getId().toString(), tecnico.getId().toString()));
//
//    }
//
//    @Test
//    void deveImpedirAtribuicaoParaChamadoFechado() {
//        Usuario usuario = criarUsuario();
//        Tecnico tecnico = criarTecnico();
//        Chamado chamado = criarChamado();
//        chamado.setStatus(StatusChamado.FECHADO);
//        service.criarChamado(chamado, usuario.getId());
//        assertThrows(ChamadoFechadoouCanceladoException.class,
//                () -> service.atribuirTecnico(chamado.getId().toString(), tecnico.getId().toString()));
//    }
//
//    @Test
//    void devePermitirCancelarChamadoSemTecnico() {
//        Usuario usuario = criarUsuario();
//        Chamado chamado = criarChamado();
//        service.criarChamado(chamado, usuario.getId());
//        service.alterarStatus(chamado.getId().toString(), StatusChamado.CANCELADO, String.valueOf(usuario.getId()));
//
//        assertEquals(StatusChamado.CANCELADO,
//                chamadoRepository.findById(chamado.getId()).orElseThrow().getStatus());
//    }
//
//    }
