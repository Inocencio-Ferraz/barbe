package br.edu.cursosifpb.barbeariaIFPB.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        description = "Dias da semana disponíveis para realização de agendamentos."
)
public enum DiaSemana {

    @Schema(description = "Segunda-feira")
    SEGUNDA,

    @Schema(description = "Terça-feira")
    TERCA,

    @Schema(description = "Quarta-feira")
    QUARTA,

    @Schema(description = "Quinta-feira")
    QUINTA,

    @Schema(description = "Sexta-feira")
    SEXTA
}