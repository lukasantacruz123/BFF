package com.example.demo.service;

import org.springframework.http.ResponseEntity;

import java.util.Map;

public interface UsuarioService {
    ResponseEntity<String> login(Map<String, String> user);
    ResponseEntity<String> registro(Map<String, Object> user);
    ResponseEntity<String> listarUsuarios(String token);
}
