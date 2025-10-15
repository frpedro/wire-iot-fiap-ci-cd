package br.com.fiap.wire.controller;

import br.com.fiap.wire.entity.SensorIOT;
import br.com.fiap.wire.service.SensorIOTService;
import io.swagger.v3.oas.annotations.Operation;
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

@RestController
@RequestMapping("/sensoriot" )
@Tag(name = "Sensor IOT", description = "Endpoint para monitoramento de sensores IOT")
public class SensorIOTController {

    @Autowired
    private SensorIOTService sensoriotService;

    @Operation(
            summary = "Verifica o status do sensor",
            description = "Retorna o status atual do sensor IOT, incluindo informações como atividade e última leitura."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Status do sensor retornado com sucesso",
                    content = { @Content(mediaType = "application/json",
                            schema = @Schema(implementation = SensorIOT.class))
                    }),
            @ApiResponse(responseCode = "404", description = "Sensor não encontrado",
                    content = { @Content(schema = @Schema()) }),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor",
                    content = { @Content(schema = @Schema()) })
    })
    @GetMapping("/status")
    public ResponseEntity<SensorIOT> getStatus() {
        return ResponseEntity.ok(sensoriotService.getStatus());
    }
}
