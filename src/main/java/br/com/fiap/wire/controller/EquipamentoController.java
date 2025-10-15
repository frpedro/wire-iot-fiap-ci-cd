package br.com.fiap.wire.controller;

import br.com.fiap.wire.entity.Equipamento;
import br.com.fiap.wire.service.EquipamentoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/equipamento" )
@Tag(name = "Equipamento", description = "Endpoint para consulta de equipamentos")
public class EquipamentoController {

    @Autowired
    private EquipamentoService equipamentoService;

    @Operation(
            summary = "Lista todos os equipamentos",
            description = "Retorna uma lista com todos os equipamentos cadastrados no sistema."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de equipamentos retornada com sucesso",
                    content = { @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = Equipamento.class)))
                    }),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor",
                    content = { @Content(schema = @Schema()) })
    })
    @GetMapping
    public ResponseEntity<List<Equipamento>> getEquipamentos() {
        return ResponseEntity.ok(equipamentoService.getAllEquipamentos());
    }
}
