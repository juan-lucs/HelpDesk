package com.juanlucas.helpdesk.model.entity;

import com.juanlucas.helpdesk.enums.CategoriaChamado;
import com.juanlucas.helpdesk.enums.PrioridadeChamado;
import com.juanlucas.helpdesk.enums.StatusChamado;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "chamado")
@Getter
@Setter
// Exclui as listas do toString() para evitaR
// query extra (o toString força o carregamento das listas)
@ToString(exclude = {"historico", "comentarios"})
public class Chamado {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(length = 250, nullable = false)
    private String titulo;

    @Column(length = 1000, nullable = false)
    private String descricao;

    @Enumerated(EnumType.STRING) // salva o NOME do enum ("ALTA"), não o número. Mais seguro se a ordem mudar.
    @Column(nullable = false)
    private CategoriaChamado categoria;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusChamado status = StatusChamado.ABERTO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PrioridadeChamado prioridade;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuarioCriador;

    @JoinColumn(name = "tecnico_id")
    @ManyToOne
    private Tecnico tecnicoResponsavel;

    public Optional<Tecnico> getTecnicoResponsavel() {
        return Optional.ofNullable(this.tecnicoResponsavel);
    }


    // UM chamado tem MUITOS históricos.
    // cascade = ALL: salvar/atualizar/deletar o chamado faz o mesmo nos históricos.
    // orphanRemoval = true: remover um histórico da lista também o apaga do banco.
    // Em Chamado
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "chamado_id", nullable = false)
    // A coluna da relação é definida pelo campo chamadoDono em Historico.
    // Inicializada para evitar NullPointerException em chamados novos.
    private List<Historico> historico = new ArrayList<>();


    // Mesma lógica do histórico: os comentários dependem do chamado,
    // então nascem, mudam e morrem junto com ele.
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY, mappedBy = "chamadoDono")
    private List<ComentarioChamado> comentarios = new ArrayList<>();

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime dataCriacao;

}
