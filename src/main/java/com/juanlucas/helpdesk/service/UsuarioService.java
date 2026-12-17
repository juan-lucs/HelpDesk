package com.juanlucas.helpdesk.service;

import com.juanlucas.helpdesk.controller.DTO.UsuarioDTO;
import com.juanlucas.helpdesk.exception.EmailJaCadastradoException;
import com.juanlucas.helpdesk.exception.UsuarioNaoEncontradoException;
import com.juanlucas.helpdesk.model.entity.Tecnico;
import com.juanlucas.helpdesk.model.entity.Usuario;
import com.juanlucas.helpdesk.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;

    private String verificarNormalizarEmail(String email) throws EmailJaCadastradoException {
        int arrobaLocal = email.lastIndexOf('@');

        String local = email.substring(0, arrobaLocal);
        String dominio = email.substring(arrobaLocal + 1);
        int mais = local.indexOf('+');
        if (mais > 0) {   // > 0 evita deixar a parte local vazia
            local = local.substring(0, mais);
        }

        StringBuilder montar = new StringBuilder();
        String email_normalizado = montar.append(local).append("@").append(dominio).toString().toLowerCase();
        if (repository.existsByEmailNormalizado(email_normalizado)) {
            throw new EmailJaCadastradoException("Email já cadastrado");
        }
        return email_normalizado;
    }

    public void salvarUsuario(Usuario usuario) throws EmailJaCadastradoException {
        var emailNormalizado = verificarNormalizarEmail(usuario.getEmail());
        usuario.setEmailNormalizado(emailNormalizado);
        repository.save(usuario);
    }

    public void salvarTecnico(Tecnico tecnico) throws EmailJaCadastradoException {
        var emailNormalizado = verificarNormalizarEmail(tecnico.getEmail());
        tecnico.setEmailNormalizado(emailNormalizado);
        if (tecnico.getEspecialidade() == null || tecnico.getEspecialidade().toString().isBlank()) {
            throw new IllegalArgumentException("A especialidade é obrigatória");
        }
        repository.save(tecnico);
    }

    public Usuario pegarPorId(UUID idUser) {
        return repository.findUsuarioByid(idUser).orElseThrow(() -> new UsuarioNaoEncontradoException("Usuário não encontrado!"));
    }

    public Tecnico pegarPorIdTecnico(UUID idUser) {
        return (Tecnico) repository.findTecnicoByid(idUser).orElseThrow(() -> new UsuarioNaoEncontradoException("Tecnico não encontrado!"));
    }

    public List<Usuario> listarTodosUsuarios() {
        return repository.findAllUsuario();
    }

    public List<Tecnico> listarTodosTecnicos() {
        return repository.findAllTecnico();
    }
}