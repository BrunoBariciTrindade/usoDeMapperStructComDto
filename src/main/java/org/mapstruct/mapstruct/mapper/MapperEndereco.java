package org.mapstruct.mapstruct.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.mapstruct.dto.ViaCepResponseDto;
import org.mapstruct.mapstruct.entity.Endereco;

@Mapper(componentModel = "spring")

public interface MapperEndereco {

    Endereco paraEndereco(ViaCepResponseDto response);
}
