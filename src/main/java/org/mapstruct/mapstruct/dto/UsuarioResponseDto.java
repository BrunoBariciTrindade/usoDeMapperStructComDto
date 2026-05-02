package org.mapstruct.mapstruct.dto;

import org.mapstruct.mapstruct.entity.Endereco;

public record UsuarioResponseDto(
        Long id,
        String nomeCliente,
        String senha,
        String email,
        Endereco endereco

) {

}
