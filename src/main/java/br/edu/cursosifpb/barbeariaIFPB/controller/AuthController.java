package br.edu.cursosifpb.barbeariaIFPB.controller;

import br.edu.cursosifpb.barbeariaIFPB.dto.LoginRequestDTO;
import br.edu.cursosifpb.barbeariaIFPB.dto.LoginResponseDTO;
import br.edu.cursosifpb.barbeariaIFPB.service.JwtService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Operation(summary = "Realizar login")
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO) {

        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(
                        loginRequestDTO.getUsername(),
                        loginRequestDTO.getPassword()
                );

        authenticationManager.authenticate(authenticationToken);

        String token = jwtService.gerarToken(loginRequestDTO.getUsername());

        return ResponseEntity.ok(new LoginResponseDTO(token));
    }
}