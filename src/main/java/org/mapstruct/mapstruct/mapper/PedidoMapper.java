package org.mapstruct.mapstruct.mapper;

import ch.qos.logback.core.model.ComponentModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.mapstruct.dto.PedidoRequestDto;
import org.mapstruct.mapstruct.dto.PedidoResponseDto;
import org.mapstruct.mapstruct.entity.PedidoEntity;
import org.springframework.jmx.export.annotation.ManagedOperationParameter;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PedidoMapper {

    PedidoEntity toEntity(PedidoRequestDto dto);

    @Mapping(source = "usuarioEntity.nomeCliente",
            target = "nomeCliente")
    PedidoResponseDto toResponseDto(PedidoEntity entity);

    List<PedidoResponseDto> toListResponseDto(List<PedidoEntity> list);
}
