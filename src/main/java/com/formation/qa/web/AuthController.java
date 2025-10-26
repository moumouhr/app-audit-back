package com.formation.qa.web;

import com.formation.qa.domain.User;
import com.formation.qa.domain.UserRole;
import com.formation.qa.repository.UserRepository;
import com.formation.qa.security.JwtService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    record AuthRequest(@NotBlank String username, @NotBlank String password) {}
    record AuthResponse(String token) {}


    private final AuthenticationManager authManager;
    private final JwtService jwt;
    private final UserRepository users;
    private final PasswordEncoder encoder;


    public AuthController(AuthenticationManager am, JwtService jwt, UserRepository users, PasswordEncoder enc){
        this.authManager = am; this.jwt = jwt; this.users = users; this.encoder = enc; }


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest req){
        if(users.existsByUsername(req.username())) return ResponseEntity.badRequest().body(Map.of("error","username already exists"));
        User u = new User(); u.setUsername(req.username()); u.setPassword(encoder.encode(req.password())); u.setRole(UserRole.USER);
        users.save(u);
        String token = jwt.generate(u.getUsername(), Map.of("role", u.getRole().name()));
        return ResponseEntity.ok(new AuthResponse(token));
    }


    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest req){
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.username(), req.password()));
        String token = jwt.generate(req.username(), Map.of());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
