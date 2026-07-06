package br.edu.cursosifpb.barbeariaIFPB.DTOs;

import io.swagger.v3.oas.annotations.media.Schema;
//um DTO de resposta para não retornar estruturas genéricas como Map.
// Isso facilita a documentação da API, melhora a manutenção do código e segue as boas práticas do desenvolvimento de APIs REST."

public class LoginResponseDTO {

    @Schema(
            description = "Token JWT utilizado para autenticação nas demais requisições.",
            example = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsInJvbGVzIjpbeyJhdXRob3JpdHkiOiJST0xFX0FETUlOIn1dLCJleHAiOjE3NTQ0MDAwMDB9..."
    )
    private String token;

    public LoginResponseDTO() {
    }

    public LoginResponseDTO(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}