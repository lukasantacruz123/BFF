package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.example.demo.requester.UsuarioRequesterImp;

import java.util.Map;

@Service
public class UsuarioServiceImp implements UsuarioService {

    @Autowired
    private UsuarioRequesterImp requester;

    @Override
    public ResponseEntity<String> login(Map<String, String> user) {
        return requester.login(user);
    }

    @Override
    public ResponseEntity<String> registro(Map<String, Object> user) {
        return requester.registro(user);
    }

    @Override
    public ResponseEntity<String> listarUsuarios(String token) {
        return requester.listarUsuarios(token);
    }
}
