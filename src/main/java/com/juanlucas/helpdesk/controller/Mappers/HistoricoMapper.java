package com.juanlucas.helpdesk.controller.Mappers;

import com.juanlucas.helpdesk.controller.DTO.HistoricoDTO;
import com.juanlucas.helpdesk.model.entity.Historico;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface HistoricoMapper {

    HistoricoDTO toDTO(Historico hist);
}
