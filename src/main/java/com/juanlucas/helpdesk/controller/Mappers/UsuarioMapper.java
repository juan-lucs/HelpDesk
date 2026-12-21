package com.juanlucas.helpdesk.controller.Mappers;

import com.juanlucas.helpdesk.controller.DTO.UsuarioDTO;
import com.juanlucas.helpdesk.model.entity.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    // preciso disso porque ao tentar cadastrar um usuário, o cliente pode mandar um JSON com {id, nome, email}, ao invés de {nome, email} como o esperado.
    // Aí o ignore = true serve para não PREENCHER o Atributo do Objeto USUARIO. Ao transformar DTO em Entidade.
    // Tudo isso por conta do POST que cria USUARIOS, e nele o próprio banco vai criar o ID
    @Mapping(target = "id", ignore = true)
    Usuario toEntity(UsuarioDTO dto);

    UsuarioDTO toDTO(Usuario user);

}
