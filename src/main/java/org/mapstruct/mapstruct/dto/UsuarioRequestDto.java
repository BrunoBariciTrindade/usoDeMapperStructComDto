package org.mapstruct.mapstruct.dto;
import jakarta.validation.constraints.*;
import org.mapstruct.mapstruct.entity.Endereco;

public record UsuarioRequestDto(
        Long id,
        @Size(min = 6, message = "Senha deve ter no mínimo 6 caracteres")
        String senha,
        String cep,
        @NotBlank(message = "Nome é obrigatório")
        String nomeCliente,
        @NotBlank(message = "Email é obrigatório")
        @Email(message = "Email inválido")
        String email,
        Endereco endereco) {

}


