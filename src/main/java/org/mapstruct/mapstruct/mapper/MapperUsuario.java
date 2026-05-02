package org.mapstruct.mapstruct.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.mapstruct.dto.UsuarioRequestDto;
import org.mapstruct.mapstruct.dto.UsuarioResponseDto;
import org.mapstruct.mapstruct.entity.Endereco;
import org.mapstruct.mapstruct.entity.UsuarioEntity;

import java.util.List;

@Mapper(componentModel = "spring")

public interface MapperUsuario {


    @Mapping(target = "endereco", ignore = true) 

    UsuarioResponseDto toResponseDTO(UsuarioEntity user);

    List<UsuarioResponseDto> toResponseDTOList(List<UsuarioEntity> usuarioEntityList);

    UsuarioEntity toEntity(UsuarioRequestDto usuarioRequestDto);
}
