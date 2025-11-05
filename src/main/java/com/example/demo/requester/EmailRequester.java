package com.example.demo.requester;

import com.example.demo.dto.EmailDTO;

public interface EmailRequester {
    void enviarCorreoConfirmacion(EmailDTO emailDTO);
}
