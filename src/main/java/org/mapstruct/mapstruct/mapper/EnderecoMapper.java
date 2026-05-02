package org.mapstruct.mapstruct.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.mapstruct.dto.EnderecoResponseDto;
import org.mapstruct.mapstruct.entity.Endereco;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EnderecoMapper {

    EnderecoResponseDto toDto(Endereco endereco);

    List<EnderecoResponseDto> toDtoList(List<Endereco> enderecos);
}
