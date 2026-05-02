package org.mapstruct.mapstruct.controller;

import org.mapstruct.mapstruct.dto.LoginRequestDto;
import org.mapstruct.mapstruct.service.UsuarioService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class Login {

    private final UsuarioService usuarioService;

    public Login(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequestDto loginDto){
        return usuarioService.login(loginDto.email(), loginDto.senha());
    }
}
