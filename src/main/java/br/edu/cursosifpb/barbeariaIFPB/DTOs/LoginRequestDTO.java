package br.edu.cursosifpb.barbeariaIFPB.DTOs;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public class LoginRequestDTO {

    @Schema(
            description = "Nome de usuário utilizado para autenticação",
            example = "admin"
    )
    @NotBlank(message = "O usuário é obrigatório.")
    private String username;

    @Schema(
            description = "Senha do usuário",
            example = "142536"
    )
    @NotBlank(message = "A senha é obrigatória.")
    private String password;

    public LoginRequestDTO() {
    }

    public LoginRequestDTO(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}