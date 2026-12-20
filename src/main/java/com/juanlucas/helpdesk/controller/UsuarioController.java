package com.juanlucas.helpdesk.controller;

import com.juanlucas.helpdesk.model.entity.Tecnico;
import com.juanlucas.helpdesk.service.UsuarioService;
import com.juanlucas.helpdesk.controller.DTO.TecnicoDTO;
import com.juanlucas.helpdesk.controller.DTO.UsuarioDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

// TODO: revisar erros, validação e rotas; consultar usuários e técnicos no contrato-api.md.
@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioService service;

    @PostMapping
    public ResponseEntity<?> salvarUsuario(@Valid @RequestBody UsuarioDTO usuario) {
            var usuarioEntidade = usuario.mapearparaUsuario();

            service.salvarUsuario(usuarioEntidade);

            // http://localhost:8080/usuario/ID DO USUARIO QUE FOI CRIADO PELO BANCOOO
            URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(usuarioEntidade.getId()).toUri();

            return ResponseEntity.created(location).build(); // Uma resposta boa, dizendo que usuario foi criado
        }
    @PostMapping("/tecnicos")
    public ResponseEntity<?> salvarTecnico(@Valid @RequestBody TecnicoDTO tecnico) {
            var tecnicoEntidade = tecnico.mapearparaTenico();
            service.salvarTecnico(tecnicoEntidade);

            // http://localhost:8080/tecnico/ID DO USUARIO QUE FOI CRIADO PELO BANCOOO
            URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(tecnicoEntidade.getId()).toUri();
            return ResponseEntity.created(location).build();
        }

    @GetMapping("{id}")
    public ResponseEntity<?> pegarPorIdUsuario(@PathVariable("id") UUID id) {
        var user = service.pegarPorId(id);
        return ResponseEntity.ok(new UsuarioDTO(user.getId(), user.getNome(), user.getEmail()));
    }

    @GetMapping("/tecnicos/{id}")
    public ResponseEntity<?> pegarPorIdTecnico(@PathVariable("id") UUID id) {
        Tecnico tecnico = service.pegarPorIdTecnico(id);
        return ResponseEntity.ok(new TecnicoDTO(tecnico.getId(), tecnico.getNome(), tecnico.getEmail(),tecnico.getEspecialidade()));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> listarTodosUsuarios() {
        List<UsuarioDTO> usuarios = service.listarTodosUsuarios().stream()
                .map(usuario -> (new UsuarioDTO(usuario.getId(), usuario.getNome(), usuario.getEmail())))
                .toList();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/tecnicos")
    public ResponseEntity<List<TecnicoDTO>> listarTodosTecnicos() {
        List<TecnicoDTO> tec= service.listarTodosTecnicos().stream()
                .map(tecnico -> (new TecnicoDTO(tecnico.getId(), tecnico.getNome(), tecnico.getEmail(), tecnico.getEspecialidade())))
                .toList();
        return ResponseEntity.ok(tec);
    }
}
