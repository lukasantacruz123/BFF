package com.example.demo.controller;

import com.example.demo.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/bff/usuario")
@CrossOrigin(origins = "http://localhost:4200")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> user) {
        return usuarioService.login(user);
    }

    @PostMapping("/registro")
    public ResponseEntity<String> registro(@RequestBody Map<String, Object> user) {
        return usuarioService.registro(user);
    }

    @GetMapping("/listar")
    public ResponseEntity<String> listarUsuarios(@RequestHeader("Authorization") String token) {
        return usuarioService.listarUsuarios(token);
    }
}
