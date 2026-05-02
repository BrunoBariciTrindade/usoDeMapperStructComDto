package org.mapstruct.mapstruct.dto;

public record ErroResponseDTO(int status,
                              String erro,
                              String mensagem) {
}
