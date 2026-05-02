package org.mapstruct.mapstruct.controller;

import jakarta.websocket.server.PathParam;
import org.mapstruct.mapstruct.dto.PedidoRequestDto;
import org.mapstruct.mapstruct.dto.PedidoResponseDto;
import org.mapstruct.mapstruct.dto.UsuarioRequestDto;
import org.mapstruct.mapstruct.service.PedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedido")
public class PedidoController {
    private final PedidoService pedidoService;
    public PedidoController(PedidoService pedidoService){
        this.pedidoService = pedidoService;
    }
    @PostMapping("/usuarios/{id}/pedidos")
    public ResponseEntity<PedidoResponseDto> postPedidoUsuario(
            @RequestBody PedidoRequestDto pedidoRequestDto,
            @PathVariable Long id){

        PedidoResponseDto response = pedidoService.postPedidoUser(pedidoRequestDto, id);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
