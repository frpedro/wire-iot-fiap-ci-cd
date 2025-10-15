package br.com.fiap.wire.controller;

import br.com.fiap.wire.entity.Setor;
import br.com.fiap.wire.service.SetorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/setor" )
@Tag(name = "Setor", description = "Endpoint para gerenciamento de setores")
public class SetorController {

    @Autowired
    private SetorService setorService;

    @Operation(
            summary = "Atualiza o responsável de um setor",
            description = "Altera o nome do responsável por um setor específico. Requer permissão de administrador.",
            security = { @SecurityRequirement(name = "bearerAuth") }
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Responsável atualizado com sucesso",
                    content = { @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Setor.class))
                    }),
            @ApiResponse(responseCode = "400", description = "Requisição inválida (ex: nome do responsável em branco)",
                    content = { @Content(schema = @Schema()) }),
            @ApiResponse(responseCode = "403", description = "Acesso negado. O usuário não tem permissão de administrador",
                    content = { @Content(schema = @Schema()) }),
            @ApiResponse(responseCode = "404", description = "Setor não encontrado",
                    content = { @Content(schema = @Schema()) })
    })
    @PreAuthorize("hasAuthority('ROLE_admin')")
    @PutMapping("/{id}/responsavel")
    public ResponseEntity<Setor> updateResponsavel(
            @Parameter(description = "ID do setor a ser atualizado", required = true)
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Novo nome do responsável pelo setor.",
                    required = true,
                    content = @Content(mediaType = "text/plain", schema = @Schema(type = "string", example = "João da Silva"))
            )
            @RequestBody String responsavel) {

        Setor updatedSetor = setorService.updateResponsavel(id, responsavel);
        return ResponseEntity.ok(updatedSetor);
    }
}
