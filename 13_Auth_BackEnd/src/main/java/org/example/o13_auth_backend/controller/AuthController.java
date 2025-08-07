package org.example.o13_auth_backend.controller;

import lombok.RequiredArgsConstructor;
import org.example.o13_auth_backend.dto.ApiResponse;
import org.example.o13_auth_backend.dto.AuthDTO;
import org.example.o13_auth_backend.dto.RegisterDTO;
import org.example.o13_auth_backend.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:63342")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerUser(@RequestBody RegisterDTO registerDTO){
        return ResponseEntity.ok(new ApiResponse(200,"user register successfully", authService.register(registerDTO)
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody AuthDTO authDTO){
        return ResponseEntity.ok(new ApiResponse(200,
                "OK",authService.authenticate(authDTO)));
    }
}
