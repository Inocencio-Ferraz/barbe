package br.edu.cursosifpb.barbeariaIFPB.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        description = "Serviços disponíveis na barbearia."
)
public enum Servicos {

    @Schema(description = "Corte de cabelo (30 min - R$10,00)")
    CORTE(10.0, 30),

    @Schema(description = "Pintura de cabelo (60 min - R$40,00)")
    PINTURA(40.0, 60),

    @Schema(description = "Barba (30 min - R$10,00)")
    BARBA(10.0, 30),

    @Schema(description = "Sobrancelha (10 min - R$5,00)")
    SOBRANCELHA(5.0, 10),

    @Schema(description = "Barbaterapia (30 min - R$20,00)")
    BARBATERAPIA(20.0, 30);

    private Double valor;
    private int duracao;

    Servicos(Double valor, int duracao) {
        this.valor = valor;
        this.duracao = duracao;
    }

    public Double getValor() {
        return valor;
    }

    public int getDuracao() {
        return duracao;
    }
}