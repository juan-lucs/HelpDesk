package com.juanlucas.helpdesk.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import com.juanlucas.helpdesk.enums.EspecialidadeEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString(exclude = "chamadosEncarregados")
@Entity
// @Table(name = "tecnico")
public class Tecnico extends Usuario{
    @NotNull(message = "A especialidade do Tecnico é obrigatória!")
    @Enumerated(EnumType.STRING)
    @Column()
    private EspecialidadeEnum especialidade;
    @JsonIgnore // TODO: migrar para DTO
    @OneToMany(mappedBy = "tecnicoResponsavel")
    private List<Chamado> chamadosEncarregados = new ArrayList<>();

}
