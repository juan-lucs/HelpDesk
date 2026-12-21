package com.juanlucas.helpdesk.controller.Mappers;

import com.juanlucas.helpdesk.controller.DTO.ChamadoDTO;
import com.juanlucas.helpdesk.model.entity.Chamado;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ChamadoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "usuarioCriador", ignore = true)       // explicação disso no mapper de usuario
    @Mapping(target = "tecnicoResponsavel", ignore = true)
    Chamado toEntity(ChamadoDTO dto);

    // VOLTA (entidade -> resposta)
    @Mapping(target = "usuarioCriadorId", source = "usuarioCriador.id") // preciso explicar para o mapper que o atributo usuarioCriador de Chamado, que é tipo Usuario, é preciso acessar essa entidade e pegar o id nela
    @Mapping(target = "tecnicoResponsavelId", expression = "java(chamado.getTecnicoResponsavel().map(t -> t.getId()).orElse(null))")
    // ISSO É BASICAMENTE O DE CIMA, porém como o Get de tecnico retorna um Optional, eu faço o .map para verificar se ele está preenchido ou não
    // o java() no inicio é porque eu preciso dizer para o mapstrcut que linguagem é esse comando.
    // esse comando só vai rodar na hora de preencher tecnicoResponsavelId, do ChamadoDTO
    ChamadoDTO toDTO(Chamado chamado);
}