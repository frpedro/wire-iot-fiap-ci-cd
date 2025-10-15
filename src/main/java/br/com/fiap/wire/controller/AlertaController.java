package br.com.fiap.wire.controller;

import br.com.fiap.wire.entity.Alerta;
import br.com.fiap.wire.service.AlertaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/alerta" )
@Tag(name = "Alerta", description = "Endpoint para gerenciamento de alertas")
public class AlertaController {

    @Autowired
    private AlertaService alertaService;

    @Operation(
            summary = "Cria um novo alerta",
            description = "Registra um novo alerta no sistema"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Alerta criado com sucesso",
                    content = { @Content(schema = @Schema(implementation = Alerta.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos",
                    content = { @Content(schema = @Schema()) }),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor",
                    content = { @Content(schema = @Schema()) })
    })
    @PostMapping
    public ResponseEntity<Alerta> createAlerta(@RequestBody Alerta alerta) {
        return new ResponseEntity<>(alertaService.createAlerta(alerta), HttpStatus.CREATED);
    }
}
