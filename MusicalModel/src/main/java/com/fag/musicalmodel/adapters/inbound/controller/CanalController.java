package com.fag.musicalmodel.adapters.inbound.controller;


import com.fag.musicalmodel.adapters.inbound.dto.canal.CanalNomeRequestDTO;
import com.fag.musicalmodel.adapters.inbound.dto.canal.CanalRequestDTO;
import com.fag.musicalmodel.adapters.inbound.dto.canal.CanalResponseDTO;
import com.fag.musicalmodel.application.usecases.CanalUseCases;
import com.fag.musicalmodel.util.mappers.CanalMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.fag.musicalmodel.infrastructure.config.JWTUserData;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/musicalmodel/canal")
@Tag(name = "Canal", description = "Canais da mesa de som do simulador. Cada simulador tem 8 canais, criados no cadastro do usuário com todos os valores em 50.")
public class CanalController {

    private final CanalUseCases canalUseCases;

    public CanalController(CanalUseCases canalUseCases) {
        this.canalUseCases = canalUseCases;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca canais por simulador", description = "Lista os canais do simulador informado pelo ID (ID do simulador), ordenados pelo ID do canal. O ALUNO só consulta os canais do próprio simulador; o ADMIN consulta qualquer um.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de canais do simulador", content = @Content(array = @ArraySchema(schema = @Schema(implementation = CanalResponseDTO.class)))),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "O simulador pertence a outro usuário"),
            @ApiResponse(responseCode = "404", description = "Simulador não encontrado")
    })
    public ResponseEntity<List<CanalResponseDTO>> getCanalsBySimulador(@PathVariable Long id,
                                                                       @AuthenticationPrincipal JWTUserData solicitante) {
        return ResponseEntity.status(HttpStatus.OK).body(canalUseCases.findBySimuladorId(id, solicitante.userId(), solicitante.isAdmin()).stream().map(CanalMapper::toResponse).toList());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Ajusta canal", description = "Grava agudo, médio, grave e volume de um canal através do ID. Todos os valores são obrigatórios e devem estar entre 0 e 100. Só o dono do simulador ou um ADMIN pode alterar.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Canal atualizado", content = @Content(schema = @Schema(implementation = CanalResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Campo ausente ou valor fora da faixa de 0 a 100"),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "O canal pertence ao simulador de outro usuário"),
            @ApiResponse(responseCode = "404", description = "Canal não encontrado")
    })
    public ResponseEntity<CanalResponseDTO> update(@PathVariable Long id, @Valid @RequestBody CanalRequestDTO canalRequestDto,
                                                    @AuthenticationPrincipal JWTUserData solicitante) {
        return ResponseEntity.status(HttpStatus.OK).body(CanalMapper.toResponse(canalUseCases.updateCanal(id, CanalMapper.toDomain(canalRequestDto),
                solicitante.userId(), solicitante.isAdmin())));
    }

    @PatchMapping("/{id}/nome")
    @Operation(summary = "Renomeia canal", description = "Altera o nome (descrição) de um canal, ex.: \"Voz principal\". O nome fica gravado e volta nas próximas sessões do usuário. Só o dono do simulador ou um ADMIN pode alterar.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(content = @Content(examples = @ExampleObject(value = "{\"nome\": \"Voz principal\"}"))))
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Canal renomeado", content = @Content(schema = @Schema(implementation = CanalResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Nome ausente, em branco ou com mais de 30 caracteres"),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "O canal pertence ao simulador de outro usuário"),
            @ApiResponse(responseCode = "404", description = "Canal não encontrado")
    })
    public ResponseEntity<CanalResponseDTO> renomear(@PathVariable Long id, @Valid @RequestBody CanalNomeRequestDTO canalNomeRequestDto,
                                                      @AuthenticationPrincipal JWTUserData solicitante) {
        return ResponseEntity.ok(CanalMapper.toResponse(canalUseCases.renomearCanal(id, canalNomeRequestDto.nome(),
                solicitante.userId(), solicitante.isAdmin())));
    }
}
