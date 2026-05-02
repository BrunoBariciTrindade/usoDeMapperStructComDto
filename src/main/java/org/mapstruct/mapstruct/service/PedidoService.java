package org.mapstruct.mapstruct.service;

import org.mapstruct.mapstruct.dto.PedidoRequestDto;
import org.mapstruct.mapstruct.dto.PedidoResponseDto;
import org.mapstruct.mapstruct.dto.UsuarioRequestDto;
import org.mapstruct.mapstruct.dto.UsuarioResponseDto;
import org.mapstruct.mapstruct.entity.PedidoEntity;
import org.mapstruct.mapstruct.entity.UsuarioEntity;
import org.mapstruct.mapstruct.exception.UsuarioNaoEncontradoException;
import org.mapstruct.mapstruct.mapper.MapperUsuario;
import org.mapstruct.mapstruct.mapper.PedidoMapper;
import org.mapstruct.mapstruct.repository.PedidoRepository;
import org.mapstruct.mapstruct.repository.UsuarioRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public  class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoMapper pedidoMapper;
    private final MapperUsuario mapperUsuario;
    private final UsuarioRepository usuarioRepository;

    public PedidoService(UsuarioRepository usuarioRepository, PedidoRepository pedidoRepository, PedidoMapper pedidoMapper, MapperUsuario mapperUsuario) {
        this.pedidoRepository = pedidoRepository;
        this.pedidoMapper = pedidoMapper;
        this.mapperUsuario = mapperUsuario;
        this.usuarioRepository = usuarioRepository;
    }

    public PedidoResponseDto postPedidoUser(
            PedidoRequestDto pedidoRequestDto,
            Long id) {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String email = authentication.getName();

        UsuarioEntity usuarioLogado =
                usuarioRepository.findByEmail(email)
                        .orElseThrow();
        if (!usuarioLogado.getId().equals(id)) {
            throw new AccessDeniedException(
                    "Você não pode criar pedidos para outro usuário."
            );
        }

        PedidoEntity entity =  pedidoMapper.toEntity(pedidoRequestDto);
        entity.setUsuarioEntity(usuarioLogado);
        entity.setNomeDoCliente(usuarioLogado.getNomeCliente());
        entity.setEnderecoCliente(usuarioLogado.getEndereco().getLogradouro());
        PedidoEntity saved = pedidoRepository.save(entity);

        return pedidoMapper.toResponseDto(saved);
    }
}
