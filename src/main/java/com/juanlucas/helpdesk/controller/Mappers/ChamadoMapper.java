package com.juanlucas.helpdesk.controller.Mappers;

import com.juanlucas.helpdesk.controller.DTO.ChamadoDTO;
import com.juanlucas.helpdesk.model.entity.Chamado;
import com.juanlucas.helpdesk.model.entity.Tecnico;
import com.juanlucas.helpdesk.model.entity.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.Optional;

@Mapper(componentModel = "spring")
public interface ChamadoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "usuarioCriador", ignore = true)       // explicação disso no mapper de usuario
    @Mapping(target = "tecnicoResponsavel", ignore = true)
    Chamado toEntity(ChamadoDTO dto);

    // VOLTA (entidade -> resposta)
    @Mapping(target = "usuarioCriadorId", source = "usuarioCriador.id")// preciso explicar para o mapper que o atributo usuarioCriador de Chamado, que é tipo Usuario,
    // é preciso acessar essa entidade e pegar o id e nome nela para colocar no DTO
    // o java() no inicio é porque eu preciso dizer para o mapstrcut que linguagem é esse comando.
    @Mapping(target = "usuarioCriadorNomeEId", expression = "java(new String[]{ chamado.getUsuarioCriador().getNome(), chamado.getUsuarioCriador().getId().toString() })")

    // esse comando só vai rodar na hora de preencher tecnicoResponsavelNomeEId, do ChamadoDTO, chamando o método
    // ideia do Claude
    @Mapping(target = "tecnicoResponsavelIdEId", source = "tecnicoResponsavel", qualifiedByName = "tecnicoNomeEId")

    @Mapping(target = "idChamado", source = "id")

    ChamadoDTO toDTO(Chamado chamado);

    @Named("tecnicoNomeEId")
    default String[] TecnicoNomeEId(Optional<Tecnico> t) {
        if (t.isPresent()) {
            return new String[]{t.map(tec -> tec.getNome()).orElseGet(null), t.map(tecnico -> tecnico.getId().toString()).orElseGet(null)};
        } else {
            return null;
        }
    }
}