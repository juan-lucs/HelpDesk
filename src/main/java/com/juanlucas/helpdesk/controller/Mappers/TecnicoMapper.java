package com.juanlucas.helpdesk.controller.Mappers;

import com.juanlucas.helpdesk.controller.DTO.TecnicoDTO;
import com.juanlucas.helpdesk.model.entity.Tecnico;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TecnicoMapper {
    Tecnico toEntity(TecnicoDTO dto);

    TecnicoDTO toDTO(Tecnico user);

}
