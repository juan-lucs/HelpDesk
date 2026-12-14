package com.juanlucas.helpdesk.controller.DTO;

import com.juanlucas.helpdesk.enums.EspecialidadeEnum;
import com.juanlucas.helpdesk.model.entity.Tecnico;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

// Como o tipo aqui já é EspecialidadeEnum, o Spring tenta converter o valor recebido
                                                    // antes mesmo de chamar o Controller que usa esse DTO, e caso não exista no enum, ele devolve
                                                    // erro 400
public record TecnicoDTO(UUID id,
                         @NotBlank(message = "O nome não deve ser nulo")
                         String nome,
                         @NotBlank(message = "O email não deve ser nulo")
                         @Email(message = "Formato de e-mail inválido")
                         String email,
                         @NotNull(message = "A epecialidade não pode ser null")
                         EspecialidadeEnum especialidade) {

    public Tecnico mapearparaTenico() {
        var t = new Tecnico();
        t.setNome(this.nome);
        t.setEmail(this.email);
        t.setEspecialidade(especialidade);
        return t;
    }
}
