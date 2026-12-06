
package com.skillconnect.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final UserRepository repo;

    public AuthController(UserRepository repo) {
        this.repo = repo;
    }

    // User Registration
    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody Map<String, String> body) {

        String name = body.get("name");
        String email = body.get("email");
        String password = body.get("password");

        if (name == null || name.isBlank()
                || email == null || !email.contains("@")
                || password == null || password.length() < 6) {

            return ResponseEntity.badRequest().body(
                Map.of("message",
                "Enter a name, valid email and password of at least 6 characters")
            );
        }

        if (repo.existsByEmail(email)) {
            return ResponseEntity.status(409).body(
                Map.of("message", "Email is already registered")
            );
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);

        // Password should be encoded before saving.
        user.setPassword(password);

        user.setRole("STUDENT");

        User savedUser = repo.save(user);

        return ResponseEntity.status(201).body(publicUser(savedUser));
    }

    // User Login
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody Map<String, String> body) {

        String email = body.get("email");
        String password = body.get("password");

        if (email == null || password == null) {
            return ResponseEntity.badRequest().body(
                Map.of("message", "Email and password are required")
            );
        }

        return repo.findByEmail(email)
            .filter(user -> user.getPassword().equals(password))
            .<ResponseEntity<?>>map(user ->
                ResponseEntity.ok(publicUser(user))
            )
            .orElseGet(() ->
                ResponseEntity.status(401).body(
                    Map.of("message", "Invalid email or password")
                )
            );
    }

    // Return user details without password
    private Map<String, Object> publicUser(User user) {
        return Map.of(
            "id", user.getId(),
            "name", user.getName(),
            "email", user.getEmail(),
            "role", user.getRole()
        );
    }
}
