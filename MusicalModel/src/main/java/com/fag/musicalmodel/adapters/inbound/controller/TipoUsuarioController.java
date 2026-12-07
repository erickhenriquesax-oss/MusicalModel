package com.fag.musicalmodel.adapters.inbound.controller;


import com.fag.musicalmodel.adapters.inbound.dto.tipoUsuario.TipoUsuarioResponseDTO;
import com.fag.musicalmodel.application.usecases.TipoUsuarioUseCases;
import com.fag.musicalmodel.util.mappers.TipoUsuarioMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/musicalmodel/tipousuario")
@Tag(name = "Tipo de Usuário", description = "Gerenciamento dos tipos (perfis) de usuário")
public class TipoUsuarioController {

    private final TipoUsuarioUseCases tipoUsuarioUseCases;

    public TipoUsuarioController(TipoUsuarioUseCases tipoUsuarioUseCases) {
        this.tipoUsuarioUseCases = tipoUsuarioUseCases;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    @Operation(summary = "Busca todos os tipos de usuário", description = "Lista todos os tipos de usuário cadastrados. Disponível somente para ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de tipos de usuário", content = @Content(array = @ArraySchema(schema = @Schema(implementation = TipoUsuarioResponseDTO.class)))),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "Operação permitida somente para ADMIN")
    })
    public ResponseEntity<List<TipoUsuarioResponseDTO>> getAllTipoUsuario(){
        return ResponseEntity.status(HttpStatus.OK).body(tipoUsuarioUseCases.findAll().stream().map(TipoUsuarioMapper::toResponse).toList());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @Operation(summary = "Deleta tipo de usuário", description = "Deleta um tipo de usuário através do ID. Disponível somente para ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tipo de usuário excluído; retorna mensagem de confirmação"),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "Operação permitida somente para ADMIN"),
            @ApiResponse(responseCode = "404", description = "Tipo de usuário não encontrado"),
            @ApiResponse(responseCode = "409", description = "Tipo de usuário em uso por usuários")
    })
    public ResponseEntity<String> deleteTipoUsuario(@PathVariable Long id){
        tipoUsuarioUseCases.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body("Tipo de Usuário Deletado");
    }
}
