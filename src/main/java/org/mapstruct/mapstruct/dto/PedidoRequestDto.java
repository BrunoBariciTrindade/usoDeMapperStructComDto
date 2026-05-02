package org.mapstruct.mapstruct.dto;

import org.mapstruct.mapstruct.entity.UsuarioEntity;

public record PedidoRequestDto(
        String produtos,
        String enderecoCliente,
        Double valorTotal,
        String status,
        String nomeCliente
) {}