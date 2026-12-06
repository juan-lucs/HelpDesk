package com.juanlucas.helpdesk.controller.DTO;

import com.juanlucas.helpdesk.Model.Entity.Usuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record UsuarioDTO(
        UUID id,
        @NotBlank(message = "O nome não deve ser nulo")
        String nome,
        @NotBlank(message = "O email não deve ser nulo")
        @Email(message = "Formato de e-mail inválido")
        String email) {
    public Usuario mapearparaUsuario() {
        var u = new Usuario();
        u.setNome(this.nome);
        u.setEmail(this.email);
        return u;
    }
}
