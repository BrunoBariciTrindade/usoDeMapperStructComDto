package org.mapstruct.mapstruct.service;

import org.mapstruct.mapstruct.apigateway.ApiBuscaCep;
import org.mapstruct.mapstruct.dto.UsuarioRequestDto;
import org.mapstruct.mapstruct.dto.UsuarioResponseDto;
import org.mapstruct.mapstruct.dto.ViaCepResponseDto;
import org.mapstruct.mapstruct.entity.Endereco;
import org.mapstruct.mapstruct.entity.UsuarioEntity;
import org.mapstruct.mapstruct.exception.GlobalExceptionHandler;
import org.mapstruct.mapstruct.exception.UsuarioNaoEncontradoException;
import org.mapstruct.mapstruct.mapper.MapperEndereco;
import org.mapstruct.mapstruct.mapper.MapperUsuario;
import org.mapstruct.mapstruct.repository.UsuarioRepository;
import org.mapstruct.mapstruct.security.JwtService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;




@Service
public class UsuarioService {
    private  final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder;
    private final UsuarioRepository usuarioRepository;
    private final MapperUsuario mapperUsuario;
    private final MapperEndereco mapperEndereco;
    private final ApiBuscaCep apiBuscaCep;
    public UsuarioService (UsuarioRepository usuarioRepository, MapperUsuario mapperUsuario, MapperEndereco mapperEndereco, ApiBuscaCep apiBuscaCep,BCryptPasswordEncoder passwordEncoder,JwtService jwtService){
        this.usuarioRepository=usuarioRepository;
        this.mapperUsuario=mapperUsuario;
        this.mapperEndereco = mapperEndereco;
        this.apiBuscaCep=apiBuscaCep;
        this.passwordEncoder=passwordEncoder;
        this.jwtService=jwtService;
    }
    public UsuarioResponseDto postUser(UsuarioRequestDto usuarioRequestDto){

        ViaCepResponseDto response = apiBuscaCep.buscarCep(usuarioRequestDto.cep());
        Endereco endereco = mapperEndereco.paraEndereco(response);

        UsuarioEntity entity = mapperUsuario.toEntity(usuarioRequestDto);

        entity.setEndereco(endereco);
        entity.setDataCriacao(LocalDateTime.now());
        entity.setSenha(passwordEncoder.encode(usuarioRequestDto.senha()));
        if (usuarioRepository.findByEmail(usuarioRequestDto.email()).isPresent()) {
            throw new RuntimeException("Email já cadastrado");
        }
        usuarioRepository.save(entity);

        return mapperUsuario.toResponseDTO(entity);
    }
    public List<UsuarioResponseDto> findAllUsers(){
        return mapperUsuario.toResponseDTOList(usuarioRepository.findAll());
    }

    public String login(String email, String senha) {

        UsuarioEntity usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Email invalido"));

        if (!passwordEncoder.matches(senha, usuario.getSenha())) {
            throw new UsuarioNaoEncontradoException("Senha invalida");
        }

        return jwtService.gerarToken(usuario.getEmail());
    }


}
