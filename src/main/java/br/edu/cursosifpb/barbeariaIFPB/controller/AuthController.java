package br.edu.cursosifpb.barbeariaIFPB.controller;

import br.edu.cursosifpb.barbeariaIFPB.DTOs.LoginRequestDTO;
import br.edu.cursosifpb.barbeariaIFPB.DTOs.LoginResponseDTO;
import br.edu.cursosifpb.barbeariaIFPB.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@Tag(
        name = "Autenticação",
        description = "Responsável pela autenticação utilizando JWT."
)
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @Operation(
            summary = "Realizar login",
            description = "Recebe usuário e senha e retorna um Token JWT."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Login realizado"),
            @ApiResponse(responseCode = "401", description = "Usuário ou senha inválidos")
    })
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @RequestBody @Valid LoginRequestDTO loginRequestDTO) {

        String token = authService.login(
                loginRequestDTO.getUsername(),
                loginRequestDTO.getPassword()
        );

        return ResponseEntity.ok(new LoginResponseDTO(token));
    }

}