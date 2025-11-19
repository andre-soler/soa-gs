package com.gs.gs_project.controllers;

import com.gs.gs_project.dto.AuthDTO;
import com.gs.gs_project.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthDTO dto) {

        String token = authService.login(dto);

        return ResponseEntity.ok().body(
                "Bearer " + token
        );
    }
}
