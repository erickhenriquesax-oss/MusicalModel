package com.fag.musicalmodel.adapters.inbound.controller;


import com.fag.musicalmodel.adapters.inbound.dto.curso.CursoRequestDTO;
import com.fag.musicalmodel.adapters.inbound.dto.curso.CursoResponseDTO;
import com.fag.musicalmodel.infrastructure.config.JWTUserData;
import com.fag.musicalmodel.infrastructure.exception.BusinessException;
import com.fag.musicalmodel.application.usecases.CursoUseCases;
import com.fag.musicalmodel.util.mappers.CursoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/musicalmodel/curso")
@Tag(name = "Curso", description = "Gerenciamento dos cursos disponíveis")
public class CursoController {

    private final CursoUseCases cursoUseCases;

    public CursoController(CursoUseCases cursoUseCases) {
        this.cursoUseCases = cursoUseCases;
    }

    @GetMapping
    @Operation(summary = "Busca todos os cursos", description = "Lista os cursos com o instrumento de cada um. ALUNO recebe apenas os cursos ativos; ADMIN recebe todos, ativos e inativos.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de cursos", content = @Content(array = @ArraySchema(schema = @Schema(implementation = CursoResponseDTO.class)))),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado")
    })
    public ResponseEntity<List<CursoResponseDTO>> getAllCurso(@AuthenticationPrincipal JWTUserData solicitante){
        return ResponseEntity.status(HttpStatus.OK).body(cursoUseCases.findAll(solicitante.isAdmin()).stream().map(CursoMapper::toResponse).toList());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @Operation(summary = "Cria curso", description = "Cria um novo curso, sempre ativo. Disponível somente para ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Curso criado", content = @Content(schema = @Schema(implementation = CursoResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Corpo inválido, campos obrigatórios ausentes ou acima do tamanho máximo"),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "Operação permitida somente para ADMIN"),
            @ApiResponse(responseCode = "404", description = "Instrumento não encontrado"),
            @ApiResponse(responseCode = "409", description = "Já existe um curso com este título")
    })
    public ResponseEntity<CursoResponseDTO> addCurso(@Valid @RequestBody CursoRequestDTO cursoRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(CursoMapper.toResponse(cursoUseCases.saveCurso(CursoMapper.toDomain(cursoRequestDto))));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{idCurso}")
    @Operation(summary = "Atualiza curso", description = "Atualiza os dados de um curso através do ID. Para ativar ou desativar, use PATCH /{idCurso}/ativo. Disponível somente para ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Curso atualizado", content = @Content(schema = @Schema(implementation = CursoResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Corpo inválido, campos obrigatórios ausentes ou acima do tamanho máximo"),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "Operação permitida somente para ADMIN"),
            @ApiResponse(responseCode = "404", description = "Curso ou instrumento não encontrado"),
            @ApiResponse(responseCode = "409", description = "Já existe outro curso com este título")
    })
    public ResponseEntity<CursoResponseDTO> updateCurso(@PathVariable Long idCurso, @Valid @RequestBody CursoRequestDTO cursoRequestDto){
        return ResponseEntity.status(HttpStatus.OK).body(CursoMapper.toResponse(cursoUseCases.updateCurso(idCurso, CursoMapper.toDomain(cursoRequestDto))));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{idCurso}/ativo")
    @Operation(summary = "Ativa ou desativa curso", description = "Altera o campo ativo do curso. Curso inativo não aceita novas matrículas. Disponível somente para ADMIN.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(content = @Content(examples = @ExampleObject(value = "{\"ativo\": false}"))))
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Status ativo atualizado", content = @Content(schema = @Schema(implementation = CursoResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Campo ativo ausente no corpo"),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "Operação permitida somente para ADMIN"),
            @ApiResponse(responseCode = "404", description = "Curso não encontrado")
    })
    public ResponseEntity<CursoResponseDTO> patchAtivo(@PathVariable Long idCurso, @RequestBody Map<String, Boolean> payload){
        Boolean ativo = payload.get("ativo");
        if (ativo == null) {
            throw BusinessException.requisicaoInvalida("O campo 'ativo' (true ou false) é obrigatório");
        }
        return ResponseEntity.ok(CursoMapper.toResponse(cursoUseCases.updateAtivo(idCurso, ativo)));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{idCurso}")
    @Operation(summary = "Deleta curso", description = "Deleta um curso através do ID. Cursos com matrículas não podem ser excluídos; desative-os. Disponível somente para ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Curso excluído"),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "Operação permitida somente para ADMIN"),
            @ApiResponse(responseCode = "404", description = "Curso não encontrado"),
            @ApiResponse(responseCode = "409", description = "Curso possui matrículas e não pode ser excluído")
    })
    public ResponseEntity<Void> deleteCurso(@PathVariable Long idCurso){
        cursoUseCases.deleteById(idCurso);
        return ResponseEntity.noContent().build();
    }
}
