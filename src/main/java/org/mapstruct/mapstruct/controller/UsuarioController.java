package org.mapstruct.mapstruct.controller;

import jakarta.validation.Valid;
import org.mapstruct.mapstruct.dto.UsuarioRequestDto;
import org.mapstruct.mapstruct.dto.UsuarioResponseDto;
import org.mapstruct.mapstruct.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {
    private final UsuarioService usuarioService;
    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService=usuarioService;
    }
    @PostMapping
    public ResponseEntity<UsuarioResponseDto> postUsuario(@RequestBody @Valid UsuarioRequestDto usuarioRequestDto){
        return ResponseEntity.ok(usuarioService.postUser(usuarioRequestDto));
    }
    @GetMapping
    public ResponseEntity <List<UsuarioResponseDto>> findAllUsers(){
        return ResponseEntity.ok(usuarioService.findAllUsers());
    }
}
