package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.EmailDTO;
import com.example.demo.service.EmailService;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/enviar-confirmacion")
    public ResponseEntity<String> enviarCorreo(@RequestBody EmailDTO emailDTO) {
        try {
            emailService.enviarCorreoConfirmacion(emailDTO);
            return ResponseEntity.ok("Correo reenviado correctamente al microservicio de email.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Error al reenviar correo: " + e.getMessage());
        }
    }
}
