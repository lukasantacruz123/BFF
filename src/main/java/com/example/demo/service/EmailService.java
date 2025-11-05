package com.example.demo.service;

import com.example.demo.dto.EmailDTO;

public interface EmailService {
    void enviarCorreoConfirmacion(EmailDTO emailDTO);
}
