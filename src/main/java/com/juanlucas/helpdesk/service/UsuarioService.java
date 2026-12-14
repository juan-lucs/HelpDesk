package com.juanlucas.helpdesk.service;

import com.juanlucas.helpdesk.exception.EmailJaCadastradoException;
import com.juanlucas.helpdesk.exception.UsuarioNaoEncontradoException;
import com.juanlucas.helpdesk.model.entity.Tecnico;
import com.juanlucas.helpdesk.model.entity.Usuario;
import com.juanlucas.helpdesk.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;

    private String verificarEmail(String email) throws EmailJaCadastradoException {
        int arroba = email.lastIndexOf('@');

        String local = email.substring(0, arroba);
        String dominio = email.substring(arroba + 1);

        int mais = local.indexOf('+');
        if (mais > 0) {   // > 0 evita deixar a parte local vazia
            local = local.substring(0, mais);
        }

        if (repository.existsByEmailNormalizado(email)) {
            throw new EmailJaCadastradoException("Email já cadastrado");
        }
        return local + "@" + dominio;
    }

    public void salvarUsuario(Usuario usuario) throws EmailJaCadastradoException {
        var emailNormalizado = verificarEmail(usuario.getEmail());
        usuario.setEmailNormalizado(emailNormalizado);
        repository.save(usuario);
    }

    public void salvarTecnico(Tecnico tecnico) throws EmailJaCadastradoException {
        verificarEmail(tecnico.getEmail());

        if (tecnico.getEspecialidade() == null || tecnico.getEspecialidade().toString().isBlank()) {
            throw new IllegalArgumentException("A especialidade é obrigatória");
        }

        repository.save(tecnico);
    }

    public Usuario pegarPorId(UUID idUser) {
        return repository.findUsuarioByid(idUser).orElseThrow(() -> new UsuarioNaoEncontradoException("Usuário não encontrado!"));
    }

    public Tecnico pegarPorIdTecnico(UUID idUser) {
        return (Tecnico) repository.findUsuarioByid(idUser).orElseThrow(() -> new UsuarioNaoEncontradoException("Tecnico não encontrado!"));
    }
}