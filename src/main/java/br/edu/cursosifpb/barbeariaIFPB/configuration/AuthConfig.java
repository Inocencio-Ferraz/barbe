package br.edu.cursosifpb.barbeariaIFPB.configuration;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class AuthConfig {

    @Autowired
    private InMemoryUserDetailsManager userDetailsManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Chave utilizada para assinar e validar o JWT
    private static final String SECRET_KEY =
            "alquimiasistemas@cod-chave-secreta-jwt-2026";

    /**
     * Realiza a autenticação do usuário e gera um token JWT.
     *
     * @param username usuário informado no login
     * @param password senha informada no login
     * @return Token JWT
     */
    public String login(String username, String password) {

        UserDetails user = userDetailsManager.loadUserByUsername(username);

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Usuário ou senha inválidos.");
        }

        return Jwts.builder()

                // usuário dono do token
                .setSubject(user.getUsername())

                // permissões do usuário
                .claim("roles", user.getAuthorities())

                // data de emissão
                .setIssuedAt(new Date())

                // expira em 24 horas
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))

                // assinatura
                .signWith(
                        SignatureAlgorithm.HS256,
                        SECRET_KEY.getBytes(StandardCharsets.UTF_8)
                )

                .compact();
    }

}