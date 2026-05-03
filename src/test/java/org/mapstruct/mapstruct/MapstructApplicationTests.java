package org.mapstruct.mapstruct;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.mapstruct.apigateway.ApiBuscaCep;
import org.mapstruct.mapstruct.dto.UsuarioRequestDto;
import org.mapstruct.mapstruct.dto.UsuarioResponseDto;
import org.mapstruct.mapstruct.dto.ViaCepResponseDto;
import org.mapstruct.mapstruct.entity.Endereco;
import org.mapstruct.mapstruct.entity.UsuarioEntity;
import org.mapstruct.mapstruct.mapper.MapperEndereco;
import org.mapstruct.mapstruct.mapper.MapperUsuario;
import org.mapstruct.mapstruct.repository.UsuarioRepository;
import org.mapstruct.mapstruct.service.UsuarioService;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
class MapstructApplicationTests {

    @Nested
    @ExtendWith(MockitoExtension.class)
    class UsuarioServiceTest {

        @InjectMocks
        private UsuarioService service;

        @Mock
        private UsuarioRepository usuarioRepository;

        @Mock
        private ApiBuscaCep apiBuscaCep;

        @Mock
        private MapperUsuario mapperUsuario;

        @Mock
        private MapperEndereco mapperEndereco;

        @Mock
        private PasswordEncoder passwordEncoder;
        @Mock
        private BCryptPasswordEncoder byCryptPasswordEncoder;
        @Test
        void deveSalvarUsuario() {

            UsuarioRequestDto request
                     = new UsuarioRequestDto(
                    100L,
                    "123456",
                    "06600000",
                    "Bruno",
                    "bruno@email.com",
                    null
            );

            ViaCepResponseDto viaCep = new ViaCepResponseDto(
                    "06600000",
                    "Rua XPTO",
                    "São Paulo",
                    "SP"
            );
            Endereco endereco = new Endereco();

            UsuarioEntity entity = new UsuarioEntity();

            UsuarioResponseDto response = new UsuarioResponseDto(
                    1L,
                    "Bruno",
                    "123456",
                    "bruno@email.com",
                    null
            );

            // comportamento dos mocks
            when(apiBuscaCep.buscarCep("06600000"))
                    .thenReturn(viaCep);

            when(mapperEndereco.paraEndereco(viaCep))
                    .thenReturn(endereco);

            when(mapperUsuario.toEntity(request))
                    .thenReturn(entity);

            when(usuarioRepository.findByEmail("bruno@email.com"))
                    .thenReturn(Optional.empty());
            when(byCryptPasswordEncoder.encode(anyString()))
                    .thenReturn("senhaCriptografada");

            when(mapperUsuario.toResponseDTO(entity))
                    .thenReturn(response);

            // execução
            UsuarioResponseDto result = service.postUser(request);

            // validações
            assertNotNull(result);

            assertEquals("Bruno", result.nomeCliente());

            verify(usuarioRepository).save(entity);

            assertEquals("senhaCriptografada", entity.getSenha());

            assertNotNull(entity.getEndereco());
        }
    }

}
