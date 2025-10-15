package br.com.fiap.wire.controller;

import br.com.fiap.wire.entity.RegistroConsumo;
import br.com.fiap.wire.service.ConsumoService;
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
@RequestMapping("/consumo" )
@Tag(name = "Consumo", description = "Endpoint para consulta de registros de consumo")
public class RegistroConsumoController {

    @Autowired
    private ConsumoService consumoService;

    @Operation(
            summary = "Lista todos os registros de consumo",
            description = "Retorna uma lista com todos os registros de consumo de energia."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de consumos retornada com sucesso",
                    content = { @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = RegistroConsumo.class)))
                    }),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor",
                    content = { @Content(schema = @Schema()) })
    })
    @GetMapping
    public ResponseEntity<List<RegistroConsumo>> getConsumos() {
        return ResponseEntity.ok(consumoService.getAllConsumos());
    }
}
