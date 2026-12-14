package com.juanlucas.helpdesk.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "usuario")
@ToString(exclude = {"chamados"})
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@Getter
@Setter
public class Usuario {


    @Id
    @GeneratedValue
    private UUID id;
    @Column( nullable = false, length = 100)
    private String nome;
    @NotBlank(message = "O email não deve ser nulo") // DataIntegrityViolationException se o email for repetido!
    @Column(nullable = false, length = 150)
    private String email;   // do jeito que o usuário digitou
    @Column(nullable = false, unique = true, length = 150)
    private String emailNormalizado; // usado para verificar duplicidade
    @JsonIgnore // TODO: migrar para DTO
    @OneToMany( fetch = FetchType.LAZY, mappedBy = "usuarioCriador")
    private List<Chamado> chamados = new ArrayList<>();

}
