package com.juanlucas.helpdesk.controller;

import com.juanlucas.helpdesk.enuma.CategoriaChamado;
import com.juanlucas.helpdesk.enuma.PrioridadeChamado;
import com.juanlucas.helpdesk.enuma.StatusChamado;
import com.juanlucas.helpdesk.model.entity.Chamado;
import com.juanlucas.helpdesk.model.entity.Usuario;
import com.juanlucas.helpdesk.service.ChamadoService;
import com.juanlucas.helpdesk.repository.UsuarioRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Transactional
class ChamadoControllerTest {

    @Autowired
    private ChamadoService service;

    @Autowired
    private WebApplicationContext webContext;

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @ParameterizedTest
    @ValueSource(strings = {"usuarioCriadorId", "idCriador"})
    void deveAbrirChamadoComIdDoCriador(String campo) throws Exception {
        var usuario = new Usuario();
        usuario.setNome("Usuário do POST");
        usuario.setEmail("post-" + UUID.randomUUID() + "@example.com");
        usuarioRepository.save(usuario);
        var mvc = MockMvcBuilders.webAppContextSetup(webContext).build();

        var resposta = mvc.perform(post("/chamado/chamado")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "titulo": "Sem acesso",
                                  "descricao": "A aplicação não abre.",
                                  "categoria": "SOFTWARE",
                                  "prioridade": "MEDIA",
                                  "%s": "%s"
                                }
                                """.formatted(campo, usuario.getId())))
                .andExpect(status().isCreated())
                .andReturn().getResponse();

        entityManager.flush();
        entityManager.clear();
        var location = resposta.getHeader("Location");
        assertNotNull(location);
        mvc.perform(get(location))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idCriador").value(usuario.getId().toString()));
    }

    @Test
    void deveInformarQuandoIdDoCriadorEstiverAusente() throws Exception {
        MockMvcBuilders.webAppContextSetup(webContext).build()
                .perform(post("/chamado/chamado")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "titulo": "Sem acesso",
                                  "descricao": "A aplicação não abre.",
                                  "categoria": "SOFTWARE",
                                  "prioridade": "MEDIA"
                                }
                                """))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.erros[0].field").value("usuarioCriadorId"));
    }

    @Test
    void deveRetornarChamadoQuandoEncontrado() {
        var usuario = new Usuario();
        usuario.setNome("Usuário controller");
        usuario.setEmail("controller-" + UUID.randomUUID() + "@example.com");
        usuarioRepository.save(usuario);

        var chamado = new Chamado();
        chamado.setTitulo("Chamado controller");
        chamado.setDescricao("Descrição");
        chamado.setCategoria(CategoriaChamado.SOFTWARE);
        chamado.setPrioridade(PrioridadeChamado.MEDIA);
        chamado.setStatus(StatusChamado.ABERTO);
        service.criarChamado(chamado, usuario.getId());

        var resposta = service.pegarPorId(chamado.getId());

        assertEquals(chamado.getId(), resposta.orElseThrow().getId());

    }

    @Test
    void deveRetornarOptionalVazioQuandoChamadoNaoExiste() {
        assertTrue(service.pegarPorId(UUID.randomUUID()).isEmpty());
    }
}
