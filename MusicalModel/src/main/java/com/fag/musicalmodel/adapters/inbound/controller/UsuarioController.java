package com.fag.musicalmodel.adapters.inbound.controller;

import com.fag.musicalmodel.application.usecases.UsuarioUseCases;
import com.fag.musicalmodel.infrastructure.config.JWTUserData;
import com.fag.musicalmodel.infrastructure.config.TokenConfig;
import com.fag.musicalmodel.adapters.inbound.dto.usuario.LoginDTO;
import com.fag.musicalmodel.adapters.inbound.dto.usuario.UsuarioRequestDTO;
import com.fag.musicalmodel.adapters.inbound.dto.usuario.LoginResponseDTO;
import com.fag.musicalmodel.adapters.inbound.dto.usuario.UsuarioResponseDTO;
import com.fag.musicalmodel.infrastructure.exception.BusinessException;
import com.fag.musicalmodel.domain.usuario.Usuario;
import com.fag.musicalmodel.util.mappers.UsuarioMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;
import java.util.Map;

@RestController
@RequestMapping("/musicalmodel/usuario")
@Tag(name = "Usuário", description = "Cadastro, autenticação e gerenciamento de usuários")
public class UsuarioController {

    private final UsuarioUseCases usuarioUseCases;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenConfig tokenConfig;

    @PostMapping("/login")
    @SecurityRequirements
    @Operation(summary = "Realiza login", description = "Autentica com e-mail e senha e retorna o token JWT junto com o ID, o nome, o papel (ALUNO/ADMIN) e o instrumento do usuário. Não exige autenticação.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Autenticação bem-sucedida; retorna o token e os dados do usuário", content = @Content(schema = @Schema(implementation = LoginResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Corpo inválido ou campos obrigatórios ausentes"),
            @ApiResponse(responseCode = "401", description = "E-mail ou senha inválidos"),
            @ApiResponse(responseCode = "403", description = "Usuário desativado")
    })
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginDTO loginDto) {

        UsernamePasswordAuthenticationToken usuarioAndSenha = new UsernamePasswordAuthenticationToken(loginDto.email().trim().toLowerCase(Locale.ROOT), loginDto.senha());
        Authentication authentication = authenticationManager.authenticate(usuarioAndSenha);
        Usuario usuario = usuarioUseCases.findByEmail(authentication.getName());
        if (!usuario.isAtivo()) {
            throw new DisabledException("Usuário desativado");
        }
        String token = tokenConfig.generateToken(usuario);
        return ResponseEntity.ok(UsuarioMapper.toLoginResponse(token, usuario));
    }

    public UsuarioController(UsuarioUseCases usuarioUseCases) {
        this.usuarioUseCases = usuarioUseCases;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    @Operation(summary = "Busca todos os usuários", description = "Lista todos os usuários cadastrados. Disponível somente para ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de usuários", content = @Content(array = @ArraySchema(schema = @Schema(implementation = UsuarioResponseDTO.class)))),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "Operação permitida somente para ADMIN")
    })
    public ResponseEntity<List<UsuarioResponseDTO>> findAll(){
        List<UsuarioResponseDTO> list = usuarioUseCases.findAll().stream()
                .map(UsuarioMapper::toResponse)
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca usuário por ID", description = "Retorna os dados do usuário informado pelo ID. O ALUNO só consulta a própria conta; o ADMIN consulta qualquer uma.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuário encontrado", content = @Content(schema = @Schema(implementation = UsuarioResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "A conta pertence a outro usuário"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<UsuarioResponseDTO> findById(@PathVariable Long id, @AuthenticationPrincipal JWTUserData solicitante){
        return ResponseEntity.ok(UsuarioMapper.toResponse(usuarioUseCases.findById(id, solicitante.userId(), solicitante.isAdmin())));
    }

    @PostMapping
    @SecurityRequirements
    @Operation(summary = "Cadastra usuário", description = "Cria um novo usuário, sempre como ALUNO (o idTipoUsuario enviado é ignorado). Também cria o simulador com 8 canais. Não exige autenticação.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Usuário criado", content = @Content(schema = @Schema(implementation = UsuarioResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Corpo inválido, campos obrigatórios ausentes ou senha acima de 72 bytes"),
            @ApiResponse(responseCode = "404", description = "Instrumento não encontrado"),
            @ApiResponse(responseCode = "409", description = "E-mail ou CPF já cadastrado")
    })
    public ResponseEntity<UsuarioResponseDTO> saveUsuario(@Valid @RequestBody UsuarioRequestDTO usuarioRequestDto) {
        Usuario usuario = UsuarioMapper.toDomain(usuarioRequestDto);
        Usuario salvo = usuarioUseCases.saveUsuario(usuario, usuarioRequestDto.idInstrumento());
        return ResponseEntity.status(HttpStatus.CREATED).body(UsuarioMapper.toResponse(salvo));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza usuário", description = "Atualiza os dados do usuário informado pelo ID. O idTipoUsuario só é aplicado quando quem chama é ADMIN; para os demais é ignorado. O ALUNO só altera a própria conta. A senha deve ter no máximo 72 bytes.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuário atualizado", content = @Content(schema = @Schema(implementation = UsuarioResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Corpo inválido ou campos obrigatórios ausentes"),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "A conta pertence a outro usuário"),
            @ApiResponse(responseCode = "404", description = "Usuário, instrumento ou tipo de usuário não encontrado"),
            @ApiResponse(responseCode = "409", description = "E-mail ou CPF já cadastrado para outro usuário")
    })
    public ResponseEntity<UsuarioResponseDTO> updateUsuario(@PathVariable Long id, @Valid @RequestBody UsuarioRequestDTO usuarioRequestDto,
                                                            @AuthenticationPrincipal JWTUserData solicitante) {
        Usuario dados = UsuarioMapper.toDomain(usuarioRequestDto);
        Usuario atualizado = usuarioUseCases.updateUsuario(id, dados, usuarioRequestDto.idInstrumento(),
                usuarioRequestDto.idTipoUsuario(), solicitante.userId(), solicitante.isAdmin());
        return ResponseEntity.ok(UsuarioMapper.toResponse(atualizado));
    }

    @PutMapping("/{id}/instrumento/{idInstrumento}")
    @Operation(summary = "Define o instrumento do usuário", description = "Grava o instrumento gratuito escolhido pelo usuário (tela de seleção após o cadastro). Recebe apenas os IDs no caminho, sem corpo. A escolha é permanente: depois de definida, só um ADMIN pode alterá-la. O usuário só pode definir o instrumento da própria conta.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Instrumento definido", content = @Content(schema = @Schema(implementation = UsuarioResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "Tentativa de definir o instrumento de outro usuário"),
            @ApiResponse(responseCode = "404", description = "Usuário ou instrumento não encontrado"),
            @ApiResponse(responseCode = "409", description = "O instrumento já foi escolhido")
    })
    public ResponseEntity<UsuarioResponseDTO> definirInstrumento(@PathVariable Long id, @PathVariable Long idInstrumento,
                                                                 @AuthenticationPrincipal JWTUserData solicitante) {
        Usuario usuario = usuarioUseCases.definirInstrumento(id, idInstrumento, solicitante.userId(), solicitante.isAdmin());
        return ResponseEntity.ok(UsuarioMapper.toResponse(usuario));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{id}/ativo")
    @Operation(summary = "Ativa ou desativa usuário", description = "Altera o campo ativo do usuário informado pelo ID. Disponível somente para ADMIN.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(content = @Content(examples = @ExampleObject(value = "{\"ativo\": true}"))))
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Status ativo atualizado", content = @Content(schema = @Schema(implementation = UsuarioResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Campo ativo ausente no corpo"),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "Operação permitida somente para ADMIN"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<UsuarioResponseDTO> patchAtivo(@PathVariable Long id, @RequestBody Map<String, Boolean> payload) {
        Boolean ativo = payload.get("ativo");
        if (ativo == null) {
            throw BusinessException.requisicaoInvalida("O campo 'ativo' (true ou false) é obrigatório");
        }
        return ResponseEntity.ok(UsuarioMapper.toResponse(usuarioUseCases.updateAtivo(id, ativo)));
    }

    @PatchMapping("/{id}/assinatura")
    @Operation(summary = "Atualiza assinatura do usuário", description = "Altera o campo assinatura do usuário informado pelo ID. O ALUNO só altera a própria conta.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(content = @Content(examples = @ExampleObject(value = "{\"assinatura\": true}"))))
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Assinatura atualizada", content = @Content(schema = @Schema(implementation = UsuarioResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Campo assinatura ausente no corpo"),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "A conta pertence a outro usuário"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<UsuarioResponseDTO> patchAssinatura(@PathVariable Long id, @RequestBody Map<String, Boolean> payload,
                                                              @AuthenticationPrincipal JWTUserData solicitante) {
        Boolean assinatura = payload.get("assinatura");
        if (assinatura == null) {
            throw BusinessException.requisicaoInvalida("O campo 'assinatura' (true ou false) é obrigatório");
        }
        return ResponseEntity.ok(UsuarioMapper.toResponse(usuarioUseCases.updateAssinatura(id, assinatura, solicitante.userId(), solicitante.isAdmin())));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @Operation(summary = "Deleta usuário", description = "Deleta um usuário através do ID. Disponível somente para ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Usuário excluído"),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "Operação permitida somente para ADMIN"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "409", description = "Usuário possui matrículas e não pode ser excluído")
    })
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        usuarioUseCases.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
