package com.fag.musicalmodel.adapters.inbound.controller;

import com.fag.musicalmodel.domain.simulador.Simulador;
import com.fag.musicalmodel.adapters.inbound.dto.simulador.SimuladorRequestDTO;
import com.fag.musicalmodel.adapters.inbound.dto.simulador.SimuladorResponseDTO;
import com.fag.musicalmodel.application.usecases.SimuladorUseCases;
import com.fag.musicalmodel.util.mappers.SimuladorMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.fag.musicalmodel.infrastructure.config.JWTUserData;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/musicalmodel/simulador")
@Tag(name = "Simulador", description = "Simulador musical vinculado ao usuário")
public class SimuladorController {

    private final SimuladorUseCases simuladorUseCases;


    public SimuladorController(SimuladorUseCases simuladorUseCases) {
        this.simuladorUseCases = simuladorUseCases;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca simulador por usuário", description = "Retorna o simulador vinculado ao usuário informado pelo ID (ID do usuário), com os seus 8 canais. O ALUNO só consulta o próprio simulador; o ADMIN consulta qualquer um.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Simulador do usuário", content = @Content(schema = @Schema(implementation = SimuladorResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "O simulador pertence a outro usuário"),
            @ApiResponse(responseCode = "404", description = "Simulador não encontrado para o usuário")
    })
    public ResponseEntity<SimuladorResponseDTO> getSimuladorByIdUsuario(@PathVariable Long id,
                                                                        @AuthenticationPrincipal JWTUserData solicitante) {
        Simulador simulador = simuladorUseCases.findByUsuarioId(id, solicitante.userId(), solicitante.isAdmin());
        return ResponseEntity.ok(SimuladorMapper.toResponse(simulador));
    }

    @PatchMapping("/{id}/volume-master")
    @Operation(summary = "Atualiza volume master", description = "Altera o volume master do simulador informado pelo ID (ID do simulador, não do usuário). O volume deve estar entre 0 e 100. Só o dono do simulador ou um ADMIN pode alterar.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Volume master atualizado", content = @Content(schema = @Schema(implementation = SimuladorResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Volume ausente, não numérico ou fora da faixa de 0 a 100"),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "O simulador pertence a outro usuário"),
            @ApiResponse(responseCode = "404", description = "Simulador não encontrado")
    })
    public ResponseEntity<SimuladorResponseDTO> updateVolumeMaster(@PathVariable Long id, @Valid @RequestBody SimuladorRequestDTO simuladorRequestDto,
                                                                    @AuthenticationPrincipal JWTUserData solicitante) {
        Simulador simulador = simuladorUseCases.updateVolumeMaster(id, simuladorRequestDto.volumeMaster(),
                solicitante.userId(), solicitante.isAdmin());
        return ResponseEntity.ok(SimuladorMapper.toResponse(simulador));
    }
}
