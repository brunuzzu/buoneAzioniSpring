package com.gooddeeds.demo.auth;

import com.gooddeeds.demo.security.JwtUtil;
import com.gooddeeds.demo.user.AppUser;
import com.gooddeeds.demo.user.AppUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Autenticazione", description = "Endpoint per la gestione dell'autenticazione e registrazione utenti")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AppUserService appUserService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    @Operation(summary = "Login utente", description = "Autentica un utente e restituisce un token JWT")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Login riuscito, token restituito"),
            @ApiResponse(responseCode = "401", description = "Credenziali non valide")
    })
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

        String token = jwtUtil.generateToken(loginRequest.getUsername());
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/register")
    @Operation(summary = "Registrazione utente", description = "Registra un nuovo utente nel sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Registrazione riuscita"),
            @ApiResponse(responseCode = "400", description = "Username già esistente o dati non validi")
    })
    public ResponseEntity<?> register(@RequestBody RegisterRequest registerRequest) {
        if (appUserService.getUserByUsername(registerRequest.getUsername()) != null) {
            return ResponseEntity.badRequest().body("Username già esistente");
        }

        AppUser newUser = new AppUser(
                registerRequest.getUsername(),
                registerRequest.getEmail(),
                passwordEncoder.encode(registerRequest.getPassword()),
                registerRequest.getNome(),
                registerRequest.getCognome());

        appUserService.createUser(newUser);
        return ResponseEntity.ok("Utente registrato con successo");
    }
}